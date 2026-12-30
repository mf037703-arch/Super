package com.example.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface AppDao {
    // User Profile
    @Query("SELECT * FROM user_profile WHERE id = 1")
    fun observeProfile(): Flow<UserProfileEntity?>

    @Query("SELECT * FROM user_profile WHERE id = 1")
    suspend fun getProfileOnce(): UserProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProfile(profile: UserProfileEntity)

    // Bank Accounts
    @Query("SELECT * FROM bank_accounts ORDER BY isPrimary DESC, linkedAt DESC")
    fun observeBanks(): Flow<List<BankAccountEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBank(bank: BankAccountEntity): Long

    @Update
    suspend fun updateBank(bank: BankAccountEntity)

    @Delete
    suspend fun deleteBank(bank: BankAccountEntity)

    @Query("UPDATE bank_accounts SET isPrimary = 0")
    suspend fun clearPrimaryBanks()

    @Query("UPDATE bank_accounts SET isPrimary = 1 WHERE id = :bankId")
    suspend fun markPrimaryBank(bankId: Int)

    @Query("UPDATE bank_accounts SET balance = :balance WHERE id = :bankId")
    suspend fun updateBankBalance(bankId: Int, balance: Double)

    // Contacts
    @Query("SELECT * FROM contacts ORDER BY lastInteracted DESC, displayName ASC")
    fun observeContacts(): Flow<List<ContactEntity>>

    @Query("SELECT * FROM contacts WHERE mobileNumber = :number LIMIT 1")
    fun observeContact(number: String): Flow<ContactEntity?>

    @Query("SELECT * FROM contacts WHERE mobileNumber = :number LIMIT 1")
    suspend fun getContactOnce(number: String): ContactEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertContact(contact: ContactEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertContactsIfMissing(contacts: List<ContactEntity>)

    // Transactions
    @Query("SELECT * FROM transactions ORDER BY timestamp DESC")
    fun observeTransactions(): Flow<List<TransactionEntity>>

    @Query("SELECT * FROM transactions WHERE recipientUpi = :upi OR recipientUpi LIKE '%' || :mobile || '%' ORDER BY timestamp DESC")
    fun observeTransactionsForRecipient(upi: String, mobile: String): Flow<List<TransactionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(tx: TransactionEntity): Long

    // Redeem Codes
    @Query("SELECT * FROM redeem_codes ORDER BY createdAt DESC")
    fun observeRedeemCodes(): Flow<List<RedeemCodeEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRedeemCode(code: RedeemCodeEntity): Long

    @Query("UPDATE redeem_codes SET redeemedClicked = 1 WHERE id = :id")
    suspend fun markRedeemClicked(id: Int)

    // Alerts
    @Query("SELECT * FROM alerts ORDER BY timestamp DESC")
    fun observeAlerts(): Flow<List<AlertEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAlert(alert: AlertEntity)

    @Query("UPDATE alerts SET isRead = 1")
    suspend fun markAllAlertsRead()
}
