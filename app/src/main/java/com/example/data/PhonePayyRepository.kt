package com.example.data

import kotlinx.coroutines.flow.Flow
import kotlin.random.Random

class PhonePayyRepository(private val dao: AppDao) {
    val profile: Flow<UserProfileEntity?> = dao.observeProfile()
    val banks: Flow<List<BankAccountEntity>> = dao.observeBanks()
    val contacts: Flow<List<ContactEntity>> = dao.observeContacts()
    val transactions: Flow<List<TransactionEntity>> = dao.observeTransactions()
    val redeemCodes: Flow<List<RedeemCodeEntity>> = dao.observeRedeemCodes()
    val alerts: Flow<List<AlertEntity>> = dao.observeAlerts()

    fun observeContact(mobile: String): Flow<ContactEntity?> = dao.observeContact(mobile)

    fun observeTransactionsForRecipient(upi: String, mobile: String): Flow<List<TransactionEntity>> =
        dao.observeTransactionsForRecipient(upi, mobile)

    suspend fun ensureProfileExists() {
        if (dao.getProfileOnce() == null) {
            dao.upsertProfile(UserProfileEntity())
        }
    }

    suspend fun updateProfile(
        displayName: String,
        mobileNumber: String,
        primaryUpiHandle: String,
        customUpiPrefix: String,
        photoUri: String?,
    ) {
        val existing = dao.getProfileOnce() ?: UserProfileEntity()
        dao.upsertProfile(
            existing.copy(
                displayName = displayName.trim().ifBlank { existing.displayName },
                mobileNumber = UpiUtils.cleanMobile(mobileNumber).ifBlank { existing.mobileNumber },
                primaryUpiHandle = primaryUpiHandle,
                customUpiPrefix = customUpiPrefix.trim(),
                photoUri = photoUri,
            ),
        )
    }

    suspend fun updateUserPhoto(photoUri: String?) {
        val existing = dao.getProfileOnce() ?: UserProfileEntity()
        dao.upsertProfile(existing.copy(photoUri = photoUri))
    }

    suspend fun toggleFingerprint(enabled: Boolean) {
        val existing = dao.getProfileOnce() ?: UserProfileEntity()
        dao.upsertProfile(existing.copy(fingerprintEnabled = enabled))
    }

    suspend fun toggleShakeToScan(enabled: Boolean) {
        val existing = dao.getProfileOnce() ?: UserProfileEntity()
        dao.upsertProfile(existing.copy(shakeToScanEnabled = enabled))
    }

    suspend fun activateWallet(initialTopUp: Double = 500.0) {
        val existing = dao.getProfileOnce() ?: UserProfileEntity()
        dao.upsertProfile(
            existing.copy(
                walletActivated = true,
                walletBalance = existing.walletBalance + initialTopUp,
            ),
        )
        dao.insertAlert(
            AlertEntity(
                title = "PhonePayy Wallet activated",
                message = "Added ${UpiUtils.formatInr(initialTopUp)} bonus wallet balance ready to spend.",
                type = "BANK",
            ),
        )
    }

    suspend fun topUpWallet(amount: Double) {
        val existing = dao.getProfileOnce() ?: UserProfileEntity()
        dao.upsertProfile(existing.copy(walletActivated = true, walletBalance = existing.walletBalance + amount))
        dao.insertTransaction(
            TransactionEntity(
                title = "Wallet Top-up",
                subtitle = "PhonePayy Wallet",
                category = "WALLET",
                amount = amount,
                isDebit = false,
                recipientName = "PhonePayy Wallet",
                recipientUpi = "wallet@phonepayy",
                bankUsed = "UPI Auto",
                utrNumber = UpiUtils.generateUtr(),
            ),
        )
    }

    suspend fun activateUpiLite(amount: Double = 1000.0) {
        val existing = dao.getProfileOnce() ?: UserProfileEntity()
        dao.upsertProfile(
            existing.copy(
                upiLiteActivated = true,
                upiLiteBalance = existing.upiLiteBalance + amount,
            ),
        )
        dao.insertAlert(
            AlertEntity(
                title = "UPI Lite activated",
                message = "Pay PIN-free up to ₹1,000 per transaction. Current balance: ${UpiUtils.formatInr(existing.upiLiteBalance + amount)}.",
                type = "BANK",
            ),
        )
    }

    suspend fun addBankAccount(item: BankCatalogItem, customPin: String = "1234", makePrimary: Boolean = true): BankAccountEntity {
        if (makePrimary) dao.clearPrimaryBanks()
        val fakeBalance = (12_450 + Random.nextInt(82_000)).toDouble()
        val branchDigits = (1000 + Random.nextInt(8999)).toString()
        val entity = BankAccountEntity(
            bankName = item.name,
            shortCode = item.shortCode,
            maskedAccount = UpiUtils.generateMaskedAccount(item.shortCode),
            ifsc = "${item.ifscPrefix}000$branchDigits",
            upiPin = customPin,
            balance = fakeBalance,
            isPrimary = makePrimary,
            colorHex = item.colorHex,
        )
        val id = dao.insertBank(entity).toInt()
        dao.insertAlert(
            AlertEntity(
                title = "${item.name} linked",
                message = "Your ${entity.maskedAccount} account is now ready for UPI payments and balance check.",
                type = "BANK",
            ),
        )
        return entity.copy(id = id)
    }

    suspend fun setPrimaryBank(bankId: Int) {
        dao.clearPrimaryBanks()
        dao.markPrimaryBank(bankId)
    }

    suspend fun removeBank(bank: BankAccountEntity) {
        dao.deleteBank(bank)
    }

    suspend fun updateBankBalance(bankId: Int, newBalance: Double) {
        dao.updateBankBalance(bankId, newBalance.coerceAtLeast(0.0))
    }

    suspend fun ensureContact(mobileNumber: String, displayName: String? = null, upiId: String? = null): ContactEntity {
        val clean = UpiUtils.cleanMobile(mobileNumber)
        val existing = dao.getContactOnce(clean)
        if (existing != null) {
            val legacyPlaceholder = existing.displayName.startsWith("UPI User", ignoreCase = true) ||
                existing.bankVerifiedName.startsWith("UPI User", ignoreCase = true) ||
                existing.bankVerifiedName == "UPI PAYEE"
            if (legacyPlaceholder) {
                val upgraded = displayName?.takeIf { it.isNotBlank() && !it.startsWith("UPI User", ignoreCase = true) } ?: "Faizan"
                val updated = existing.copy(
                    displayName = if (existing.displayName.startsWith("UPI User", ignoreCase = true)) upgraded else existing.displayName,
                    bankVerifiedName = if (existing.bankVerifiedName.startsWith("UPI User", ignoreCase = true) || existing.bankVerifiedName == "UPI PAYEE") upgraded.uppercase() else existing.bankVerifiedName,
                )
                dao.upsertContact(updated)
                return updated
            }
            return existing
        }
        val effectiveDisplay = displayName?.takeIf { it.isNotBlank() } ?: "Faizan"
        val verified = if (displayName.isNullOrBlank()) UpiUtils.resolveVerifiedName(clean) else displayName.uppercase()
        val contact = ContactEntity(
            mobileNumber = clean,
            displayName = effectiveDisplay,
            bankVerifiedName = verified,
            upiId = upiId?.takeIf { it.isNotBlank() } ?: "$clean@ybl",
            avatarColorHex = UpiUtils.pickAvatarColor(clean),
            isUpiUser = true,
            lastInteracted = System.currentTimeMillis(),
        )
        dao.upsertContact(contact)
        return contact
    }

    suspend fun updateContactNameAndPhoto(mobileNumber: String, newName: String, newPhotoUri: String?) {
        val existing = dao.getContactOnce(mobileNumber) ?: ensureContact(mobileNumber)
        dao.upsertContact(
            existing.copy(
                displayName = newName.trim().ifBlank { existing.displayName },
                photoUri = newPhotoUri,
                lastInteracted = System.currentTimeMillis(),
            ),
        )
    }

    suspend fun recordPayment(
        title: String,
        subtitle: String,
        category: String,
        amount: Double,
        recipientName: String,
        recipientUpi: String,
        bank: BankAccountEntity?,
        isRedeem: Boolean = false,
        storeType: String? = null,
        bonusLabel: String = "",
        metalGramsDelta: Double = 0.0,
    ): TransactionEntity {
        val utr = UpiUtils.generateUtr()
        val redeemCode = if (isRedeem) UpiUtils.generateRedeemCode() else null
        val bankLabel = bank?.maskedAccount ?: "PhonePayy Wallet"

        // Deduct from selected bank if present and sufficient
        if (bank != null) {
            val newBal = (bank.balance - amount).coerceAtLeast(0.0)
            dao.updateBank(bank.copy(balance = newBal))
        }

        // Update gold/silver holdings if buying precious metals
        if (category == "GOLD" || category == "SILVER") {
            val profile = dao.getProfileOnce() ?: UserProfileEntity()
            val updated = if (category == "GOLD") {
                profile.copy(goldGrams = profile.goldGrams + metalGramsDelta)
            } else {
                profile.copy(silverGrams = profile.silverGrams + metalGramsDelta)
            }
            dao.upsertProfile(updated)
        }

        // Touch contact recency if mobile matches
        val possibleMobile = UpiUtils.cleanMobile(recipientUpi.substringBefore("@"))
        if (possibleMobile.length == 10) {
            val existing = dao.getContactOnce(possibleMobile)
            if (existing != null) {
                dao.upsertContact(existing.copy(lastInteracted = System.currentTimeMillis()))
            }
        }

        val tx = TransactionEntity(
            title = title,
            subtitle = subtitle,
            category = category,
            amount = amount,
            isDebit = true,
            status = "SUCCESS",
            recipientName = recipientName,
            recipientUpi = recipientUpi,
            bankUsed = bankLabel,
            utrNumber = utr,
            redeemCode = redeemCode,
            storeType = storeType,
        )
        val id = dao.insertTransaction(tx).toInt()

        if (redeemCode != null && storeType != null) {
            dao.insertRedeemCode(
                RedeemCodeEntity(
                    code = redeemCode,
                    amount = amount,
                    storeType = storeType,
                    bonusLabel = bonusLabel,
                ),
            )
            dao.insertAlert(
                AlertEntity(
                    title = if (storeType == "GOOGLE_PLAY") "Google Play code ready!" else "App Store code ready!",
                    message = "${UpiUtils.formatInr(amount)} code generated: $redeemCode. Tap to redeem.",
                    type = "REDEEM",
                ),
            )
        } else {
            dao.insertAlert(
                AlertEntity(
                    title = "Paid ${UpiUtils.formatInr(amount)}",
                    message = "$title to $recipientName via $bankLabel (UTR: $utr).",
                    type = "PAYMENT",
                ),
            )
        }

        return tx.copy(id = id)
    }

    suspend fun markRedeemClicked(id: Int) {
        dao.markRedeemClicked(id)
    }

    suspend fun markAllAlertsRead() {
        dao.markAllAlertsRead()
    }
}
