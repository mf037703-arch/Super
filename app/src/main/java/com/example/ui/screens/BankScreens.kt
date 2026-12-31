package com.example.ui.screens

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Backspace
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.AddCircleOutline
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.CreditCard
import androidx.compose.material.icons.filled.DeleteOutline
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.PriorityHigh
import androidx.compose.material.icons.filled.Savings
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Stars
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import com.example.data.BankAccountEntity
import com.example.data.BankCatalogItem
import com.example.data.CatalogData
import com.example.data.UpiUtils
import com.example.data.UserProfileEntity
import com.example.ui.components.AnimatedSuccessCheck
import com.example.ui.components.BankLogoBadge
import com.example.ui.components.CreditLineUpiIcon
import com.example.ui.components.GooglePlayTriangleIcon
import com.example.ui.components.OrangePillProcessingLoader
import com.example.ui.components.PercentGreenBadge
import com.example.ui.components.PhonePayyTopBar
import com.example.ui.components.RuPayCardIcon
import com.example.ui.components.SbiCardTiltedArt
import com.example.ui.components.UpiLiteNoteBoltIcon
import com.example.ui.components.UpiLogoMark
import com.example.ui.components.WalletRealIcon
import com.example.ui.theme.BrandIndigoDark
import com.example.ui.theme.BrandPurple
import com.example.ui.theme.BrandPurpleLight
import com.example.ui.theme.DividerSubtle
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.JetBrainsMono
import com.example.ui.theme.SuccessGreen
import com.example.ui.theme.SuccessGreenBg
import com.example.ui.theme.SurfaceMuted
import com.example.ui.theme.SurfaceWhite
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import kotlinx.coroutines.delay

@Composable
fun AddBankScreen(
    initialMobile: String = "8858540668",
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onLinkBank: (BankCatalogItem, (BankAccountEntity) -> Unit) -> Unit,
    onBankLinkedDone: () -> Unit,
) {
    var query by remember { mutableStateOf("") }
    var pendingVerifyBank by remember { mutableStateOf<BankCatalogItem?>(null) }
    var verifiedMobile by remember { mutableStateOf(UpiUtils.cleanMobile(initialMobile).ifBlank { "8858540668" }) }
    var linkingBank by remember { mutableStateOf<BankCatalogItem?>(null) }
    var linkedAccount by remember { mutableStateOf<BankAccountEntity?>(null) }

    val popular = remember { CatalogData.banks.filter { it.popular } }
    val filteredAll = remember(query) {
        if (query.isBlank()) CatalogData.banks else CatalogData.banks.filter {
            it.name.contains(query, ignoreCase = true) || it.shortCode.contains(query, ignoreCase = true)
        }
    }

    LaunchedEffect(linkingBank) {
        val target = linkingBank ?: return@LaunchedEffect
        linkedAccount = null
        delay(1250L)
        onLinkBank(target) { created ->
            linkedAccount = created
        }
    }

    pendingVerifyBank?.let { bank ->
        VerifyDeviceAndMobileScreen(
            initialMobile = verifiedMobile,
            onClose = { pendingVerifyBank = null },
            onVerifyAndProceed = { enteredMobile ->
                verifiedMobile = enteredMobile
                pendingVerifyBank = null
                linkingBank = bank
            },
        )
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite),
    ) {
        PhonePayyTopBar(title = "UPI Bank Accounts", onBack = onBack, onHelp = onHelp)

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            item {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    placeholder = { Text("Search by bank name", color = Color(0xFFA1A1AA), fontWeight = FontWeight.Medium) },
                    leadingIcon = { Icon(Icons.Filled.Search, contentDescription = null, tint = TextPrimary) },
                    singleLine = true,
                    shape = RoundedCornerShape(30.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = Color(0xFFF3EFFB),
                        focusedContainerColor = BrandPurpleLight,
                        unfocusedBorderColor = Color.Transparent,
                        focusedBorderColor = BrandPurple,
                    ),
                    modifier = Modifier.fillMaxWidth().testTag("add_bank_search_input"),
                )
            }

            if (query.isBlank()) {
                item {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        "POPULAR BANKS",
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.4.sp, fontWeight = FontWeight.Bold),
                        color = TextSecondary,
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        popular.chunked(3).forEach { rowItems ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                rowItems.forEach { bank ->
                                    Column(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clip(RoundedCornerShape(14.dp))
                                            .clickable { pendingVerifyBank = bank }
                                            .padding(vertical = 8.dp, horizontal = 4.dp)
                                            .testTag("bank_popular_${bank.shortCode}"),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                    ) {
                                        BankLogoBadge(
                                            bankIdentifier = bank.shortCode,
                                            size = 64.dp,
                                            withWhiteRing = true,
                                        )
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Text(
                                            text = bank.name,
                                            style = MaterialTheme.typography.bodySmall.copy(
                                                fontWeight = FontWeight.Bold,
                                                lineHeight = 16.sp,
                                            ),
                                            color = Color(0xFF4B5563),
                                            textAlign = TextAlign.Center,
                                            maxLines = 2,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                    }
                                }
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }

            item {
                Surface(
                    color = Color(0xFFF6F6F9),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        "ALL BANKS",
                        style = MaterialTheme.typography.labelSmall.copy(letterSpacing = 1.6.sp, fontWeight = FontWeight.Bold),
                        color = TextSecondary,
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 10.dp),
                    )
                }
            }

            items(filteredAll, key = { it.name }) { bank ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { pendingVerifyBank = bank }
                        .padding(vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    BankLogoBadge(
                        bankIdentifier = bank.name,
                        size = 42.dp,
                        withWhiteRing = true,
                    )
                    Spacer(modifier = Modifier.width(14.dp))
                    Text(
                        text = bank.name,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = TextPrimary,
                        modifier = Modifier.weight(1f),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = TextSecondary)
                }
                HorizontalDivider(color = Color(0xFFF1F1F5))
            }
        }
    }

    linkingBank?.let { bank ->
        Dialog(onDismissRequest = {}) {
            Surface(color = SurfaceWhite, shape = RoundedCornerShape(24.dp)) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    val linked = linkedAccount
                    if (linked == null) {
                        BankLogoBadge(bankIdentifier = bank.shortCode, size = 58.dp, withWhiteRing = true)
                        Spacer(modifier = Modifier.height(16.dp))
                        OrangePillProcessingLoader(width = 108.dp, height = 36.dp)
                        Spacer(modifier = Modifier.height(16.dp))
                        Text("Fetching bank account...", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold))
                        Text("Verifying your mobile with ${bank.name}", style = MaterialTheme.typography.bodySmall, color = TextSecondary, textAlign = TextAlign.Center)
                    } else {
                        AnimatedSuccessCheck(size = 88.dp)
                        Spacer(modifier = Modifier.height(12.dp))
                        Text("Bank Account Linked!", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.Bold), color = SuccessGreen)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(linked.bankName, style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold))
                        Text("${linked.maskedAccount} • ${linked.ifsc}", style = MaterialTheme.typography.bodySmall.copy(fontFamily = JetBrainsMono), color = TextSecondary)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text("Your scannable QR is now active in Profile", style = MaterialTheme.typography.labelSmall, color = BrandPurple)
                        Spacer(modifier = Modifier.height(18.dp))
                        Button(
                            onClick = {
                                linkingBank = null
                                linkedAccount = null
                                onBankLinkedDone()
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                            modifier = Modifier.fillMaxWidth().testTag("bank_linked_done_btn"),
                        ) {
                            Text("Done")
                        }
                    }
                }
            }
        }
    }
}

private sealed interface BalanceCheckStage {
    data object Idle : BalanceCheckStage
    data class EnterPin(val bank: BankAccountEntity) : BalanceCheckStage
    data class Fetching(val bank: BankAccountEntity) : BalanceCheckStage
    data class Success(val bank: BankAccountEntity) : BalanceCheckStage
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckBalanceScreen(
    profile: UserProfileEntity,
    banks: List<BankAccountEntity>,
    onBack: () -> Unit,
    onHelp: () -> Unit,
    onAddBank: () -> Unit,
    onDeviceVerify: () -> Unit,
    onCreditCard: () -> Unit,
    onGoldSavings: () -> Unit,
    onGooglePlay: () -> Unit,
    onMobileRecharge: () -> Unit,
    onActivateWallet: () -> Unit,
    onTopUpWallet: (Double) -> Unit,
    onActivateUpiLite: () -> Unit,
    onUpdateBankBalance: (bankId: Int, newBalance: Double) -> Unit,
    onRemoveBank: (BankAccountEntity) -> Unit,
) {
    var stage by remember { mutableStateOf<BalanceCheckStage>(BalanceCheckStage.Idle) }
    var editingBank by remember { mutableStateOf<BankAccountEntity?>(null) }
    var showChooseWallet by remember { mutableStateOf(false) }
    var showAddPaymentSheet by remember { mutableStateOf(false) }

    // Keep displayed bank synced when user edits balance in Room
    LaunchedEffect(banks) {
        val currentStage = stage
        if (currentStage is BalanceCheckStage.Success) {
            banks.firstOrNull { it.id == currentStage.bank.id }?.let { fresh ->
                stage = BalanceCheckStage.Success(fresh)
            }
        }
    }

    LaunchedEffect(stage) {
        val current = stage
        if (current is BalanceCheckStage.Fetching) {
            delay(1150L)
            val fresh = banks.firstOrNull { it.id == current.bank.id } ?: current.bank
            stage = BalanceCheckStage.Success(fresh)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite),
    ) {
        PhonePayyTopBar(title = "", onBack = onBack, onHelp = onHelp)

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            // Bold Check Balance Heading matching screenshot
            item {
                Text(
                    text = "Check Balance",
                    style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = TextPrimary,
                    modifier = Modifier.padding(bottom = 8.dp),
                )
            }

            // Enjoy 10% savings* / Apply For PhonePayy SBI Card card matching screenshot
            item {
                Surface(
                    color = SurfaceWhite,
                    shape = RoundedCornerShape(18.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(18.dp))
                        .clickable(onClick = onCreditCard),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Get 10% rewards point*",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                                color = TextPrimary,
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "On Bills, insurance & more",
                                style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.Medium),
                                color = TextSecondary,
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        SbiCardTiltedArt()
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
            }

            // Linked Bank Accounts matching screenshot rows + quick Edit pencil
            if (banks.isNotEmpty()) {
                items(banks, key = { it.id }) { bank ->
                    val last4 = UpiUtils.extractLast4(bank.maskedAccount)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { stage = BalanceCheckStage.EnterPin(bank) }
                            .padding(vertical = 12.dp, horizontal = 4.dp)
                            .testTag("balance_bank_${bank.id}"),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        BankLogoBadge(
                            bankIdentifier = bank.shortCode,
                            size = 44.dp,
                            withWhiteRing = true,
                        )
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "${bank.bankName} - $last4",
                                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                                color = TextPrimary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                            )
                            Text(
                                text = "Bank Account",
                                style = MaterialTheme.typography.bodySmall,
                                color = TextSecondary,
                            )
                        }
                        IconButton(
                            onClick = { editingBank = bank },
                            modifier = Modifier.testTag("edit_bank_balance_btn_${bank.id}"),
                        ) {
                            Icon(
                                Icons.Filled.Edit,
                                contentDescription = "Edit balance",
                                tint = BrandPurple,
                                modifier = Modifier.size(20.dp),
                            )
                        }
                        Icon(
                            Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = "Check balance",
                            tint = TextSecondary,
                        )
                    }
                    HorizontalDivider(color = Color(0xFFF3F4F6))
                }
            }

            // PhonePayy Wallet row (opens Choose your Wallet modal!)
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .clickable {
                            if (profile.walletActivated) onTopUpWallet(500.0) else showChooseWallet = true
                        }
                        .padding(vertical = 14.dp, horizontal = 4.dp)
                        .testTag("check_balance_wallet_row"),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    WalletRealIcon(size = 44.dp)
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("PhonePayy Wallet", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = TextPrimary)
                        Spacer(modifier = Modifier.height(2.dp))
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                            if (!profile.walletActivated) {
                                PercentGreenBadge(size = 17.dp)
                            }
                            Text(
                                text = if (profile.walletActivated) "Balance: ${UpiUtils.formatInr(profile.walletBalance, true)}" else "Earn up to 2% cashback",
                                style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                                color = Color(0xFF15803D),
                            )
                        }
                    }
                    Text(
                        text = if (profile.walletActivated) "+ ₹500" else "Activate",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                        color = BrandPurple,
                    )
                }
                HorizontalDivider(color = Color(0xFFF3F4F6))
            }

            // RuPay Credit Card on UPI row
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .clickable(onClick = onCreditCard)
                        .padding(vertical = 14.dp, horizontal = 4.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    RuPayCardIcon(size = 44.dp)
                    Spacer(modifier = Modifier.width(14.dp))
                    Text(
                        text = "RuPay Credit Card on UPI",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = TextPrimary,
                        modifier = Modifier.weight(1f),
                    )
                    Text(
                        text = "Link Now",
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                        color = BrandPurple,
                    )
                }
                HorizontalDivider(color = Color(0xFFF3F4F6))
            }

            // Add new payment method row (opens UPI Lite / Credit Line / Bank modal sheet)
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .clickable { showAddPaymentSheet = true }
                        .padding(vertical = 14.dp, horizontal = 4.dp)
                        .testTag("check_balance_add_upi_btn"),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .border(2.dp, TextPrimary, CircleShape),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(Icons.Filled.AddCircleOutline, contentDescription = null, tint = TextPrimary, modifier = Modifier.size(26.dp))
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Add new payment method", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold), color = TextPrimary)
                        Text(
                            text = if (profile.upiLiteActivated) "UPI Lite Active • ₹${profile.upiLiteBalance.toInt()}" else "UPI Lite, Credit Line & Bank Account",
                            style = MaterialTheme.typography.bodySmall,
                            color = if (profile.upiLiteActivated) SuccessGreen else TextSecondary,
                        )
                    }
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = TextSecondary)
                }
            }

            // Subtle UPI Lite quick activation strip if not active
            if (!profile.upiLiteActivated) {
                item {
                    Spacer(modifier = Modifier.height(6.dp))
                    Surface(
                        color = BrandPurpleLight,
                        shape = RoundedCornerShape(14.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable(onClick = onActivateUpiLite),
                    ) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            BankLogoBadge(bankIdentifier = "UPI_LITE", size = 38.dp)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Activate UPI Lite", style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                                Text("PIN-free fast payments up to ₹1,000", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                            }
                            Text("Enable", color = BrandPurple, fontWeight = FontWeight.ExtraBold)
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(24.dp))
                Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("POWERED BY", style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = TextSecondary)
                    Spacer(modifier = Modifier.height(4.dp))
                    UpiLogoMark(fontSizeSp = 22f, showTagline = true)
                }
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }

    // Full-screen Check Balance PIN / Orange Fetching Ring / Balance Check Successful overlay
    when (val current = stage) {
        is BalanceCheckStage.Idle -> Unit
        is BalanceCheckStage.EnterPin -> {
            Dialog(
                onDismissRequest = { stage = BalanceCheckStage.Idle },
                properties = DialogProperties(usePlatformDefaultWidth = false),
            ) {
                CheckBalancePinScreen(
                    bank = current.bank,
                    onSubmitPin = { stage = BalanceCheckStage.Fetching(current.bank) },
                    onClose = { stage = BalanceCheckStage.Idle },
                )
            }
        }
        is BalanceCheckStage.Fetching -> {
            Dialog(
                onDismissRequest = {},
                properties = DialogProperties(usePlatformDefaultWidth = false),
            ) {
                FetchingBalanceScreen()
            }
        }
        is BalanceCheckStage.Success -> {
            Dialog(
                onDismissRequest = { stage = BalanceCheckStage.Idle },
                properties = DialogProperties(usePlatformDefaultWidth = false),
            ) {
                BalanceCheckSuccessScreen(
                    bank = current.bank,
                    onEditBalance = { editingBank = current.bank },
                    onGoldClick = {
                        stage = BalanceCheckStage.Idle
                        onGoldSavings()
                    },
                    onPlayClick = {
                        stage = BalanceCheckStage.Idle
                        onGooglePlay()
                    },
                    onRechargeClick = {
                        stage = BalanceCheckStage.Idle
                        onMobileRecharge()
                    },
                    onDone = { stage = BalanceCheckStage.Idle },
                )
            }
        }
    }

    // Edit Bank Balance Dialog (persists directly in Room!)
    editingBank?.let { bank ->
        EditBankBalanceDialog(
            bank = bank,
            onDismiss = { editingBank = null },
            onSave = { newAmount ->
                onUpdateBankBalance(bank.id, newAmount)
                editingBank = null
            },
            onUnlink = {
                onRemoveBank(bank)
                editingBank = null
                stage = BalanceCheckStage.Idle
            },
        )
    }

    // Choose your Wallet Dialog (matching Screenshot_20261230-225337)
    if (showChooseWallet) {
        ChooseWalletDialog(
            onDismiss = { showChooseWallet = false },
            onGetStarted = {
                showChooseWallet = false
                onActivateWallet()
            },
        )
    }

    // Add new payment method Modal Bottom Sheet (matching Screenshot_20261231-124329)
    if (showAddPaymentSheet) {
        ModalBottomSheet(
            onDismissRequest = { showAddPaymentSheet = false },
            containerColor = SurfaceWhite,
            shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp)
                    .padding(bottom = 26.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Text(
                        text = "Add new payment method",
                        style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                        color = TextPrimary,
                    )
                    IconButton(onClick = { showAddPaymentSheet = false }) {
                        Icon(Icons.Filled.Close, contentDescription = "Close", tint = TextPrimary)
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))

                // UPI Lite Row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .clickable {
                            showAddPaymentSheet = false
                            onActivateUpiLite()
                        }
                        .padding(vertical = 14.dp, horizontal = 4.dp)
                        .testTag("sheet_upi_lite_row"),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    UpiLiteNoteBoltIcon(size = 44.dp)
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("UPI Lite", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                        Text("Pin-less payments up to ₹1,000", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium), color = TextSecondary)
                    }
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Color(0xFF9CA3AF))
                }
                HorizontalDivider(color = Color(0xFFF3F4F6))

                // Credit Line on UPI Row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .clickable {
                            showAddPaymentSheet = false
                            onDeviceVerify()
                        }
                        .padding(vertical = 14.dp, horizontal = 4.dp)
                        .testTag("sheet_credit_line_row"),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    CreditLineUpiIcon(size = 44.dp)
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Credit Line on UPI", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                        Text("Instant credit backed by your bank", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium), color = TextSecondary)
                    }
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Color(0xFF9CA3AF))
                }
                HorizontalDivider(color = Color(0xFFF3F4F6))

                // Bank Account Row
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .clickable {
                            showAddPaymentSheet = false
                            onAddBank()
                        }
                        .padding(vertical = 14.dp, horizontal = 4.dp)
                        .testTag("sheet_add_bank_row"),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(BrandPurpleLight),
                        contentAlignment = Alignment.Center,
                    ) {
                        Icon(Icons.Filled.AccountBalance, contentDescription = null, tint = BrandPurple, modifier = Modifier.size(24.dp))
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Add Bank Account", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                        Text("Link savings or current UPI bank", style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium), color = TextSecondary)
                    }
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Color(0xFF9CA3AF))
                }
            }
        }
    }
}

@Composable
private fun CheckBalancePinScreen(
    bank: BankAccountEntity,
    onSubmitPin: (String) -> Unit,
    onClose: () -> Unit,
) {
    var pin by remember { mutableStateOf("") }
    val last4 = UpiUtils.extractLast4(bank.maskedAccount)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .statusBarsPadding()
            .navigationBarsPadding(),
    ) {
        // Top header: UPI logo + X
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            UpiLogoMark(fontSizeSp = 22f, showTagline = true)
            IconButton(onClick = onClose, modifier = Modifier.testTag("balance_pin_close_btn")) {
                Icon(Icons.Filled.Close, contentDescription = "Close", tint = Color(0xFF8E9099), modifier = Modifier.size(30.dp))
            }
        }

        // CURRENT : Bank Name - last4
        Text(
            text = "CURRENT : ${bank.bankName} - $last4",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
            color = TextPrimary,
            modifier = Modifier.padding(horizontal = 16.dp),
        )

        Spacer(modifier = Modifier.height(10.dp))

        // Soft lavender-blue pill banner matching Screenshot_20261230-225322
        Surface(
            color = Color(0xFFE9ECF8),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "You are checking your\naccount balance",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold),
                    color = TextPrimary,
                    modifier = Modifier.weight(1f),
                )
                Box(contentAlignment = Alignment.BottomEnd) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .border(2.dp, TextPrimary, RoundedCornerShape(4.dp)),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text("₹", fontSize = 24.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                    }
                    Box(
                        modifier = Modifier
                            .background(Color(0xFFE9ECF8), CircleShape)
                            .padding(horizontal = 2.dp),
                    ) {
                        Text("?", fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = TextPrimary)
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(0.7f))

        // Enter your PIN + 6 navy-blue circles matching screenshot
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "Enter your PIN",
                style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold),
                color = TextPrimary,
            )
            Spacer(modifier = Modifier.height(28.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(18.dp)) {
                repeat(6) { idx ->
                    val filled = idx < pin.length
                    val dotScale by animateFloatAsState(
                        targetValue = if (filled) 1f else 0f,
                        animationSpec = spring(dampingRatio = 0.55f, stiffness = Spring.StiffnessMedium),
                        label = "bal_pin_$idx",
                    )
                    Box(
                        modifier = Modifier
                            .size(28.dp)
                            .clip(CircleShape)
                            .background(if (filled) Color(0xFF001C8C) else Color.Transparent)
                            .border(
                                width = 1.6.dp,
                                color = if (filled) Color(0xFF001C8C) else Color(0xFF374151),
                                shape = CircleShape,
                            )
                            .scale(if (filled) 0.9f + (0.1f * dotScale) else 1f),
                    )
                }
            }
            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = "Demo PIN: enter any 6 digits",
                style = MaterialTheme.typography.labelSmall,
                color = TextSecondary,
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        // Amber warning row
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(22.dp)
                    .clip(CircleShape)
                    .background(Color(0xFFFBBF24)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(Icons.Filled.PriorityHigh, contentDescription = null, tint = Color.White, modifier = Modifier.size(14.dp))
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Never enter your UPI PIN to receive money",
                style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold),
                color = TextPrimary,
            )
        }

        // Rounded pill keypad matching Screenshot_20261230-225322
        val keyRows = listOf(
            listOf("1", "2", "3"),
            listOf("4", "5", "6"),
            listOf("7", "8", "9"),
        )
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFEBECEF))
                .padding(horizontal = 10.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            keyRows.forEach { row ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    row.forEach { digit ->
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .height(60.dp)
                                .shadow(1.dp, RoundedCornerShape(30.dp))
                                .clip(RoundedCornerShape(30.dp))
                                .background(SurfaceWhite)
                                .clickable { if (pin.length < 6) pin += digit }
                                .testTag("bal_pin_key_$digit"),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(digit, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                        }
                    }
                }
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(60.dp)
                        .shadow(1.dp, RoundedCornerShape(30.dp))
                        .clip(RoundedCornerShape(30.dp))
                        .background(Color(0xFFC5C7D4))
                        .clickable { if (pin.isNotEmpty()) pin = pin.dropLast(1) }
                        .testTag("bal_pin_key_DEL"),
                    contentAlignment = Alignment.Center,
                ) {
                    Icon(Icons.AutoMirrored.Filled.Backspace, contentDescription = "Delete", tint = TextPrimary, modifier = Modifier.size(26.dp))
                }
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(60.dp)
                        .shadow(1.dp, RoundedCornerShape(30.dp))
                        .clip(RoundedCornerShape(30.dp))
                        .background(Color(0xFFD5D7DB))
                        .clickable { if (pin.length < 6) pin += "0" }
                        .testTag("bal_pin_key_0"),
                    contentAlignment = Alignment.Center,
                ) {
                    Text("0", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = TextPrimary)
                }
                val canCheck = pin.length == 6
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(60.dp)
                        .shadow(1.dp, RoundedCornerShape(30.dp))
                        .clip(RoundedCornerShape(30.dp))
                        .background(if (canCheck) Color(0xFF4A2587) else Color(0xFF7B63A6))
                        .clickable(enabled = canCheck) { onSubmitPin(pin) }
                        .testTag("bal_pin_check_btn"),
                    contentAlignment = Alignment.Center,
                ) {
                    Text("Check", fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = Color.White)
                }
            }
        }
    }
}

@Composable
private fun FetchingBalanceScreen() {
    val transition = rememberInfiniteTransition(label = "fetch_bal")
    val angle by transition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(950, easing = LinearEasing)),
        label = "fetch_bal_angle",
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(modifier = Modifier.weight(1f))
        Canvas(modifier = Modifier.size(116.dp)) {
            val strokeWidth = 10.dp.toPx()
            drawArc(
                color = Color(0xFFF39C12),
                startAngle = angle,
                sweepAngle = 240f,
                useCenter = false,
                style = Stroke(width = strokeWidth, cap = StrokeCap.Round),
            )
        }
        Spacer(modifier = Modifier.height(34.dp))
        Text(
            text = "Fetching bank balance",
            style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.ExtraBold),
            color = TextPrimary,
        )
        Spacer(modifier = Modifier.weight(1f))
        Text(
            text = "Please do not press back or close the app",
            style = MaterialTheme.typography.bodyMedium.copy(fontWeight = FontWeight.SemiBold),
            color = Color(0xFF6B7280),
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 36.dp),
        )
    }
}

@Composable
private fun BalanceCheckSuccessScreen(
    bank: BankAccountEntity,
    onEditBalance: () -> Unit,
    onGoldClick: () -> Unit,
    onPlayClick: () -> Unit,
    onRechargeClick: () -> Unit,
    onDone: () -> Unit,
) {
    val last4 = UpiUtils.extractLast4(bank.maskedAccount)
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .statusBarsPadding()
            .navigationBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(modifier = Modifier.height(28.dp))
        // Soft green badge with crisp check matching Screenshot_20261230-225329
        Box(
            modifier = Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(Color(0xFFE6F4EA)),
            contentAlignment = Alignment.Center,
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(Color(0xFF1B8A2F)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(Icons.Filled.Check, contentDescription = null, tint = Color.White, modifier = Modifier.size(28.dp))
            }
        }
        Spacer(modifier = Modifier.height(14.dp))
        Text(
            text = "Balance check successful",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
            color = TextPrimary,
        )
        Spacer(modifier = Modifier.height(18.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            BankLogoBadge(bankIdentifier = bank.shortCode, size = 34.dp, withWhiteRing = true)
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = "${bank.bankName} - $last4",
                style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                color = TextPrimary,
            )
        }
        Spacer(modifier = Modifier.height(18.dp))
        Text(
            text = "Available Balance",
            style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.SemiBold),
            color = TextPrimary,
        )
        Spacer(modifier = Modifier.height(4.dp))
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .clip(RoundedCornerShape(12.dp))
                .clickable(onClick = onEditBalance)
                .padding(horizontal = 12.dp, vertical = 4.dp)
                .testTag("balance_success_amount_row"),
        ) {
            Text(
                text = UpiUtils.formatInr(bank.balance, showDecimals = true),
                fontSize = 36.sp,
                fontWeight = FontWeight.ExtraBold,
                color = TextPrimary,
                letterSpacing = (-0.5).sp,
            )
            Spacer(modifier = Modifier.width(8.dp))
            Box(
                modifier = Modifier
                    .size(30.dp)
                    .clip(CircleShape)
                    .background(BrandPurpleLight),
                contentAlignment = Alignment.Center,
            ) {
                Icon(Icons.Filled.Edit, contentDescription = "Edit balance", tint = BrandPurple, modifier = Modifier.size(16.dp))
            }
        }
        Text(
            text = "Tap balance to edit",
            style = MaterialTheme.typography.labelSmall,
            color = TextSecondary,
        )

        Spacer(modifier = Modifier.height(26.dp))

        // Clean PhonePayy services strip (no third-party ads!)
        Surface(
            color = Color(0xFFF6F5FA),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Quick PhonePayy Services",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.ExtraBold),
                    color = TextPrimary,
                )
                Spacer(modifier = Modifier.height(12.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceAround,
                ) {
                    QuickServiceShortcut("Gold Vault", Color(0xFFFFFBEB), onGoldClick) {
                        Icon(Icons.Filled.Savings, contentDescription = null, tint = Color(0xFFD97706), modifier = Modifier.size(26.dp))
                    }
                    QuickServiceShortcut("Play Store", Color(0xFFECFDF5), onPlayClick) {
                        GooglePlayTriangleIcon(size = 26.dp)
                    }
                    QuickServiceShortcut("Recharge", Color(0xFFEFF6FF), onRechargeClick) {
                        Icon(Icons.Filled.PhoneAndroid, contentDescription = null, tint = Color(0xFF1D4ED8), modifier = Modifier.size(26.dp))
                    }
                    QuickServiceShortcut("Rewards", BrandPurpleLight, onPlayClick) {
                        Icon(Icons.Filled.Stars, contentDescription = null, tint = BrandPurple, modifier = Modifier.size(26.dp))
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))
        HorizontalDivider(color = Color(0xFFECEEF2))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp)
                .clickable(onClick = onDone)
                .testTag("balance_success_done_btn"),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = "DONE",
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFF4A148C),
                letterSpacing = 1.sp,
            )
        }
    }
}

@Composable
private fun QuickServiceShortcut(
    label: String,
    bgColor: Color,
    onClick: () -> Unit,
    icon: @Composable () -> Unit,
) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onClick)
            .padding(6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier
                .size(50.dp)
                .clip(RoundedCornerShape(14.dp))
                .background(bgColor),
            contentAlignment = Alignment.Center,
        ) {
            icon()
        }
        Spacer(modifier = Modifier.height(6.dp))
        Text(label, style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold), color = TextPrimary)
    }
}

@Composable
private fun EditBankBalanceDialog(
    bank: BankAccountEntity,
    onDismiss: () -> Unit,
    onSave: (Double) -> Unit,
    onUnlink: () -> Unit,
) {
    var text by remember(bank.id) { mutableStateOf(String.format("%.2f", bank.balance)) }
    val parsed = text.toDoubleOrNull()

    Dialog(onDismissRequest = onDismiss) {
        Surface(color = SurfaceWhite, shape = RoundedCornerShape(22.dp)) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text("Edit Balance", style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold))
                Spacer(modifier = Modifier.height(4.dp))
                Text("${bank.bankName} • ${bank.maskedAccount}", style = MaterialTheme.typography.bodySmall, color = TextSecondary)
                Spacer(modifier = Modifier.height(14.dp))
                OutlinedTextField(
                    value = text,
                    onValueChange = { input -> text = input.filter { it.isDigit() || it == '.' }.take(12) },
                    label = { Text("Available Balance (₹)") },
                    prefix = { Text("₹ ") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth().testTag("edit_balance_input"),
                )
                Spacer(modifier = Modifier.height(16.dp))
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                    OutlinedButton(onClick = onDismiss, modifier = Modifier.weight(1f)) { Text("Cancel") }
                    Button(
                        onClick = { if (parsed != null && parsed >= 0.0) onSave(parsed) },
                        enabled = parsed != null && parsed >= 0.0,
                        colors = ButtonDefaults.buttonColors(containerColor = BrandPurple),
                        modifier = Modifier.weight(1f).testTag("edit_balance_save_btn"),
                    ) { Text("Save") }
                }
                Spacer(modifier = Modifier.height(6.dp))
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .clickable(onClick = onUnlink)
                        .padding(vertical = 10.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Text("Unlink bank account", color = ErrorRed, style = MaterialTheme.typography.labelLarge.copy(fontWeight = FontWeight.Bold))
                }
            }
        }
    }
}

@Composable
private fun ChooseWalletDialog(
    onDismiss: () -> Unit,
    onGetStarted: () -> Unit,
) {
    var selectedTier by remember { mutableStateOf(0) } // 0 = ₹2 Lakh, 1 = ₹10,000

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(SurfaceWhite)
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 20.dp),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp),
                horizontalArrangement = Arrangement.Start,
            ) {
                IconButton(onClick = onDismiss) {
                    Icon(Icons.Filled.Close, contentDescription = "Close", tint = TextPrimary, modifier = Modifier.size(28.dp))
                }
            }
            Text(
                text = "Choose your Wallet",
                style = MaterialTheme.typography.displaySmall.copy(fontWeight = FontWeight.ExtraBold),
                color = TextPrimary,
            )
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "Select the Wallet option that suits your need",
                style = MaterialTheme.typography.bodyLarge,
                color = TextSecondary,
            )
            Spacer(modifier = Modifier.height(24.dp))

            WalletTierCard(
                title = "Max balance: ₹2 Lakh",
                badgeText = "RECOMMENDED",
                selected = selectedTier == 0,
                bullets = listOf(
                    "Instant Wallet to Wallet transfer",
                    "Wallet to Bank transfer supported",
                    "Use wallet balance for bills & recharges",
                ),
                onClick = { selectedTier = 0 },
            )
            Spacer(modifier = Modifier.height(14.dp))
            WalletTierCard(
                title = "Max balance: ₹10,000",
                badgeText = null,
                selected = selectedTier == 1,
                bullets = listOf(
                    "Quick setup with mobile number",
                    "Fast checkout for daily spends",
                ),
                onClick = { selectedTier = 1 },
            )

            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = onGetStarted,
                shape = RoundedCornerShape(28.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6B00D6)),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .padding(bottom = 0.dp)
                    .testTag("wallet_get_started_btn"),
            ) {
                Text("Get Started", style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.ExtraBold), color = Color.White)
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}

@Composable
private fun WalletTierCard(
    title: String,
    badgeText: String?,
    selected: Boolean,
    bullets: List<String>,
    onClick: () -> Unit,
) {
    Surface(
        color = if (selected) BrandPurpleLight.copy(alpha = 0.45f) else SurfaceWhite,
        shape = RoundedCornerShape(18.dp),
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = if (selected) 2.dp else 1.dp,
                color = if (selected) BrandPurple else Color(0xFFE5E7EB),
                shape = RoundedCornerShape(18.dp),
            )
            .clickable(onClick = onClick),
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    if (badgeText != null) {
                        Surface(color = SuccessGreen, shape = RoundedCornerShape(6.dp)) {
                            Text(
                                text = badgeText,
                                color = Color.White,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.ExtraBold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                    }
                    Text(title, style = MaterialTheme.typography.titleLarge.copy(fontWeight = FontWeight.ExtraBold), color = TextPrimary)
                }
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(CircleShape)
                        .border(2.dp, if (selected) BrandPurple else Color(0xFF9CA3AF), CircleShape),
                    contentAlignment = Alignment.Center,
                ) {
                    if (selected) {
                        Box(modifier = Modifier.size(12.dp).clip(CircleShape).background(BrandPurple))
                    }
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            bullets.forEach { bullet ->
                Row(
                    modifier = Modifier.padding(vertical = 3.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Icon(Icons.Filled.CheckCircle, contentDescription = null, tint = SuccessGreen, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(bullet, style = MaterialTheme.typography.bodyMedium, color = TextPrimary)
                }
            }
        }
    }
}

/**
 * Full-screen "Verify Device And Mobile Number" SIM verification screen
 * matching Screenshot_20261231-150518 before linking a bank account.
 */
@Composable
private fun VerifyDeviceAndMobileScreen(
    initialMobile: String,
    onClose: () -> Unit,
    onVerifyAndProceed: (String) -> Unit,
) {
    androidx.activity.compose.BackHandler(onBack = onClose)
    var mobileDigits by remember { mutableStateOf(UpiUtils.cleanMobile(initialMobile)) }
    var selectedSim by remember { mutableStateOf<Int?>(null) }
    var verifying by remember { mutableStateOf(false) }

    LaunchedEffect(verifying) {
        if (verifying) {
            delay(1100L)
            onVerifyAndProceed(mobileDigits)
        }
    }

    val canSend = mobileDigits.length == 10 && selectedSim != null && !verifying

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(SurfaceWhite)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(horizontal = 20.dp),
    ) {
        Spacer(modifier = Modifier.height(6.dp))
        IconButton(
            onClick = onClose,
            modifier = Modifier.testTag("verify_mobile_close_btn"),
        ) {
            Icon(Icons.Filled.Close, contentDescription = "Close", tint = TextPrimary, modifier = Modifier.size(26.dp))
        }

        Spacer(modifier = Modifier.height(10.dp))
        Text(
            text = "Verify Device And Mobile Number",
            style = MaterialTheme.typography.headlineMedium.copy(fontWeight = FontWeight.ExtraBold),
            color = TextPrimary,
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = "We need to send SMS from your mobile number to verify your device",
            style = MaterialTheme.typography.bodyLarge.copy(fontWeight = FontWeight.Medium),
            color = TextSecondary,
        )

        Spacer(modifier = Modifier.height(26.dp))

        // Main bordered card matching Screenshot_20261231-150518
        Surface(
            color = SurfaceWhite,
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .border(1.dp, Color(0xFFE5E7EB), RoundedCornerShape(18.dp)),
        ) {
            Column(modifier = Modifier.padding(18.dp)) {
                Text(
                    text = "Send SMS from",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                    color = TextPrimary,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = "+91",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = TextPrimary,
                    )
                    androidx.compose.foundation.text.BasicTextField(
                        value = mobileDigits,
                        onValueChange = { raw -> mobileDigits = raw.filter { it.isDigit() }.take(10) },
                        singleLine = true,
                        textStyle = androidx.compose.ui.text.TextStyle(
                            fontSize = 24.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = TextPrimary,
                            letterSpacing = 0.5.sp,
                        ),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                        decorationBox = { inner ->
                            if (mobileDigits.isEmpty()) {
                                Text("Enter 10-digit number", fontSize = 20.sp, color = Color(0xFF9CA3AF), fontWeight = FontWeight.Bold)
                            }
                            inner()
                        },
                        modifier = Modifier
                            .weight(1f)
                            .padding(start = 2.dp)
                            .testTag("verify_device_mobile_input"),
                    )
                }

                Spacer(modifier = Modifier.height(14.dp))

                // Peach warning strip with orange left accent bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(8.dp))
                        .background(Color(0xFFFFEDE0)),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Box(
                        modifier = Modifier
                            .width(4.dp)
                            .height(40.dp)
                            .background(Color(0xFFE65100)),
                    )
                    Text(
                        text = "Standard SMS charges may apply",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                SimRadioRow(
                    simNumber = 1,
                    label = "Sim 1 - Unknown",
                    badgeColor = Color(0xFF9CCC8C),
                    selected = selectedSim == 1,
                    onClick = { selectedSim = 1 },
                )
                Spacer(modifier = Modifier.height(18.dp))
                SimRadioRow(
                    simNumber = 2,
                    label = "Sim 2 - Unknown",
                    badgeColor = Color(0xFFECEEF2),
                    selected = selectedSim == 2,
                    onClick = { selectedSim = 2 },
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = { verifying = true },
                    enabled = canSend,
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF6B00D6),
                        disabledContainerColor = Color(0xFFECECEC),
                        disabledContentColor = Color(0xFF7A7A7A),
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(54.dp)
                        .testTag("verify_send_sms_btn"),
                ) {
                    if (verifying) {
                        androidx.compose.material3.CircularProgressIndicator(
                            modifier = Modifier.size(20.dp),
                            strokeWidth = 2.5.dp,
                            color = Color.White,
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Text("Verifying SIM ${selectedSim ?: 1}...", fontWeight = FontWeight.ExtraBold, fontSize = 16.sp)
                    } else {
                        Text(
                            text = "Send SMS",
                            fontSize = 16.sp,
                            fontWeight = FontWeight.ExtraBold,
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Text(
            text = "We may create multiple UPI IDs to ensure seamless payments even during bank failures. You may receive the same update from your bank.",
            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold, lineHeight = 18.sp),
            color = TextSecondary,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(bottom = 18.dp),
        )
    }
}

@Composable
private fun SimRadioRow(
    simNumber: Int,
    label: String,
    badgeColor: Color,
    selected: Boolean,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 6.dp, horizontal = 2.dp)
            .testTag("sim_radio_$simNumber"),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .width(26.dp)
                .height(34.dp)
                .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 10.dp, bottomStart = 4.dp, bottomEnd = 4.dp))
                .background(badgeColor),
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = simNumber.toString(),
                fontSize = 15.sp,
                fontWeight = FontWeight.ExtraBold,
                color = if (simNumber == 1) Color(0xFF14532D) else TextPrimary,
            )
        }
        Spacer(modifier = Modifier.width(16.dp))
        Text(
            text = label,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary,
            modifier = Modifier.weight(1f),
        )
        Box(
            modifier = Modifier
                .size(24.dp)
                .clip(CircleShape)
                .border(2.dp, if (selected) BrandPurple else Color(0xFF9CA3AF), CircleShape),
            contentAlignment = Alignment.Center,
        ) {
            if (selected) {
                Box(modifier = Modifier.size(12.dp).clip(CircleShape).background(BrandPurple))
            }
        }
    }
}

