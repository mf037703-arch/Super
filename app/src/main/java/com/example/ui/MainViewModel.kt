package com.example.ui

import android.app.Application
import android.net.Uri
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.AlertEntity
import com.example.data.AppDatabase
import com.example.data.BankAccountEntity
import com.example.data.BankCatalogItem
import com.example.data.ContactEntity
import com.example.data.PhonePayyRepository
import com.example.data.RedeemCodeEntity
import com.example.data.TransactionEntity
import com.example.data.UpiUtils
import com.example.data.UserProfileEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.File
import java.io.FileOutputStream

data class PaymentRequest(
    val title: String,
    val subtitle: String,
    val category: String,
    val recipientName: String,
    val recipientUpi: String,
    val initialAmount: Double? = null,
    val amountEditable: Boolean = true,
    val isRedeemCode: Boolean = false,
    val storeType: String? = null, // GOOGLE_PLAY or APP_STORE
    val bonusLabel: String = "",
    val metalGramsDelta: Double = 0.0,
)

sealed interface PaymentFlowState {
    data object Hidden : PaymentFlowState
    data class Confirm(
        val request: PaymentRequest,
        val amount: Double,
        val note: String,
        val selectedBankId: Int?,
    ) : PaymentFlowState

    data class EnterPin(
        val request: PaymentRequest,
        val amount: Double,
        val note: String,
        val bank: BankAccountEntity?,
    ) : PaymentFlowState

    data class Processing(
        val request: PaymentRequest,
        val amount: Double,
    ) : PaymentFlowState

    data class Success(
        val transaction: TransactionEntity,
        val request: PaymentRequest,
    ) : PaymentFlowState
}

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    private val repository = PhonePayyRepository(db.appDao())

    val profile: StateFlow<UserProfileEntity> = repository.profile
        .filterNotNull()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserProfileEntity())

    val banks: StateFlow<List<BankAccountEntity>> = repository.banks
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val contacts: StateFlow<List<ContactEntity>> = repository.contacts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val transactions: StateFlow<List<TransactionEntity>> = repository.transactions
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val redeemCodes: StateFlow<List<RedeemCodeEntity>> = repository.redeemCodes
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val alerts: StateFlow<List<AlertEntity>> = repository.alerts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _paymentFlow = MutableStateFlow<PaymentFlowState>(PaymentFlowState.Hidden)
    val paymentFlow: StateFlow<PaymentFlowState> = _paymentFlow.asStateFlow()

    private val _toastMessage = MutableSharedFlow<String>()
    val toastMessage: SharedFlow<String> = _toastMessage.asSharedFlow()

    init {
        viewModelScope.launch {
            repository.ensureProfileExists()
        }
    }

    fun observeContact(mobile: String): Flow<ContactEntity?> = repository.observeContact(mobile)

    fun observeTransactionsForRecipient(upi: String, mobile: String): Flow<List<TransactionEntity>> =
        repository.observeTransactionsForRecipient(upi, mobile)

    fun startPayment(request: PaymentRequest) {
        val primaryBankId = banks.value.firstOrNull { it.isPrimary }?.id ?: banks.value.firstOrNull()?.id
        _paymentFlow.value = PaymentFlowState.Confirm(
            request = request,
            amount = request.initialAmount ?: 0.0,
            note = "",
            selectedBankId = primaryBankId,
        )
    }

    fun proceedToPin(amount: Double, note: String, bankId: Int?) {
        val current = _paymentFlow.value as? PaymentFlowState.Confirm ?: return
        if (amount <= 0.0) {
            emitToast("Enter a valid amount greater than ₹0")
            return
        }
        val selectedBank = banks.value.firstOrNull { it.id == bankId } ?: banks.value.firstOrNull()
        _paymentFlow.value = PaymentFlowState.EnterPin(
            request = current.request,
            amount = amount,
            note = note,
            bank = selectedBank,
        )
    }

    fun submitPinAndPay(pin: String) {
        val current = _paymentFlow.value as? PaymentFlowState.EnterPin ?: return
        if (pin.length < 6) {
            emitToast("Enter your 6-digit UPI PIN")
            return
        }
        viewModelScope.launch {
            _paymentFlow.value = PaymentFlowState.Processing(current.request, current.amount)
            delay(1350L)
            val tx = repository.recordPayment(
                title = current.request.title,
                subtitle = current.note.ifBlank { current.request.subtitle },
                category = current.request.category,
                amount = current.amount,
                recipientName = current.request.recipientName,
                recipientUpi = current.request.recipientUpi,
                bank = current.bank,
                isRedeem = current.request.isRedeemCode,
                storeType = current.request.storeType,
                bonusLabel = current.request.bonusLabel,
                metalGramsDelta = current.request.metalGramsDelta,
            )
            _paymentFlow.value = PaymentFlowState.Success(tx, current.request)
        }
    }

    fun dismissPaymentFlow() {
        _paymentFlow.value = PaymentFlowState.Hidden
    }

    fun updateProfile(
        displayName: String,
        mobileNumber: String,
        handle: String,
        customPrefix: String,
        photoUri: String?,
    ) {
        viewModelScope.launch {
            repository.updateProfile(displayName, mobileNumber, handle, customPrefix, photoUri)
            emitToast("Profile & UPI ID updated")
        }
    }

    fun persistPickedImage(uri: Uri, prefix: String, onSaved: (String) -> Unit) {
        viewModelScope.launch {
            val savedPath = withContext(Dispatchers.IO) {
                try {
                    val context = getApplication<Application>()
                    val dir = File(context.filesDir, "avatars").apply { mkdirs() }
                    val file = File(dir, "${prefix}_${System.currentTimeMillis()}.jpg")
                    context.contentResolver.openInputStream(uri)?.use { input ->
                        FileOutputStream(file).use { output ->
                            input.copyTo(output)
                        }
                    }
                    Uri.fromFile(file).toString()
                } catch (_: Exception) {
                    uri.toString()
                }
            }
            onSaved(savedPath)
        }
    }

    fun updateUserPhoto(uri: Uri) {
        persistPickedImage(uri, "user_pfp") { path ->
            viewModelScope.launch {
                repository.updateUserPhoto(path)
                emitToast("Profile photo updated")
            }
        }
    }

    fun updateContactProfile(mobile: String, newName: String, photoUri: String?) {
        viewModelScope.launch {
            repository.updateContactNameAndPhoto(mobile, newName, photoUri)
            emitToast("Contact updated")
        }
    }

    fun ensureContact(mobile: String, displayName: String? = null, upiId: String? = null, onReady: (ContactEntity) -> Unit) {
        viewModelScope.launch {
            val contact = repository.ensureContact(mobile, displayName, upiId)
            onReady(contact)
        }
    }

    fun linkBank(item: BankCatalogItem, onDone: (BankAccountEntity) -> Unit) {
        viewModelScope.launch {
            val linked = repository.addBankAccount(item, makePrimary = true)
            emitToast("${item.name} linked successfully!")
            onDone(linked)
        }
    }

    fun setPrimaryBank(bankId: Int) {
        viewModelScope.launch {
            repository.setPrimaryBank(bankId)
            emitToast("Primary bank account updated")
        }
    }

    fun removeBank(bank: BankAccountEntity) {
        viewModelScope.launch {
            repository.removeBank(bank)
            emitToast("${bank.bankName} unlinked")
        }
    }

    fun updateBankBalance(bankId: Int, newBalance: Double) {
        viewModelScope.launch {
            repository.updateBankBalance(bankId, newBalance)
            emitToast("Balance updated to ${UpiUtils.formatInr(newBalance, showDecimals = true)}")
        }
    }

    fun activateWallet() {
        viewModelScope.launch {
            repository.activateWallet(500.0)
            emitToast("Wallet activated with ₹500 balance")
        }
    }

    fun topUpWallet(amount: Double) {
        viewModelScope.launch {
            repository.topUpWallet(amount)
            emitToast("${UpiUtils.formatInr(amount)} added to wallet")
        }
    }

    fun activateUpiLite() {
        viewModelScope.launch {
            repository.activateUpiLite(1000.0)
            emitToast("UPI Lite activated with ₹1,000 limit")
        }
    }

    fun toggleFingerprint(enabled: Boolean) {
        viewModelScope.launch {
            repository.toggleFingerprint(enabled)
        }
    }

    fun toggleShakeToScan(enabled: Boolean) {
        viewModelScope.launch {
            repository.toggleShakeToScan(enabled)
        }
    }

    fun markRedeemClicked(id: Int) {
        viewModelScope.launch { repository.markRedeemClicked(id) }
    }

    fun markAllAlertsRead() {
        viewModelScope.launch { repository.markAllAlertsRead() }
    }

    fun emitToast(msg: String) {
        viewModelScope.launch { _toastMessage.emit(msg) }
    }
}
