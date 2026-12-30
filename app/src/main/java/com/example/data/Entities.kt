package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey val id: Int = 1,
    val displayName: String = "Mohd Rais",
    val mobileNumber: String = "8858540668",
    val primaryUpiHandle: String = "ybl",
    val customUpiPrefix: String = "",
    val photoUri: String? = null,
    val walletBalance: Double = 0.0,
    val walletActivated: Boolean = false,
    val upiLiteBalance: Double = 0.0,
    val upiLiteActivated: Boolean = false,
    val goldGrams: Double = 0.0,
    val silverGrams: Double = 0.0,
    val fingerprintEnabled: Boolean = false,
    val shakeToScanEnabled: Boolean = true,
)

@Entity(tableName = "bank_accounts")
data class BankAccountEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val bankName: String,
    val shortCode: String,
    val maskedAccount: String,
    val ifsc: String,
    val upiPin: String = "1234",
    val balance: Double,
    val isPrimary: Boolean = false,
    val colorHex: Long = 0xFF1565C0,
    val linkedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "contacts")
data class ContactEntity(
    @PrimaryKey val mobileNumber: String,
    val displayName: String,
    val bankVerifiedName: String,
    val upiId: String,
    val photoUri: String? = null,
    val avatarColorHex: Long = 0xFF6A1B9A,
    val isUpiUser: Boolean = true,
    val lastInteracted: Long = System.currentTimeMillis(),
)

@Entity(tableName = "transactions")
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val subtitle: String,
    val category: String, // TRANSFER, RECHARGE, REDEEM_CODE, BILL, GOLD, SILVER, WALLET, BANK
    val amount: Double,
    val isDebit: Boolean = true,
    val status: String = "SUCCESS",
    val recipientName: String,
    val recipientUpi: String,
    val bankUsed: String,
    val utrNumber: String,
    val redeemCode: String? = null,
    val storeType: String? = null, // GOOGLE_PLAY or APP_STORE
    val timestamp: Long = System.currentTimeMillis(),
)

@Entity(tableName = "redeem_codes")
data class RedeemCodeEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val code: String,
    val amount: Double,
    val storeType: String, // GOOGLE_PLAY or APP_STORE
    val bonusLabel: String = "",
    val createdAt: Long = System.currentTimeMillis(),
    val redeemedClicked: Boolean = false,
)

@Entity(tableName = "alerts")
data class AlertEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val message: String,
    val type: String, // PAYMENT, REDEEM, OFFER, BANK
    val timestamp: Long = System.currentTimeMillis(),
    val isRead: Boolean = false,
)
