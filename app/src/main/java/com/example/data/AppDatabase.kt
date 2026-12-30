package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        UserProfileEntity::class,
        BankAccountEntity::class,
        ContactEntity::class,
        TransactionEntity::class,
        RedeemCodeEntity::class,
        AlertEntity::class,
    ],
    version = 1,
    exportSchema = false,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun appDao(): AppDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "phonepayy_db",
                )
                    .addCallback(SeedCallback())
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class SeedCallback : Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                CoroutineScope(Dispatchers.IO).launch {
                    val dao = database.appDao()
                    dao.upsertProfile(UserProfileEntity())
                    dao.insertContactsIfMissing(defaultContacts())
                }
            }
        }
    }
}

fun defaultContacts(): List<ContactEntity> = listOf(
    ContactEntity(
        mobileNumber = "9026067206",
        displayName = "+919026067206",
        bankVerifiedName = "SURESH KUMAR VERMA",
        upiId = "9026067206@ybl",
        avatarColorHex = 0xFF1F9D77,
    ),
    ContactEntity(
        mobileNumber = "9599271146",
        displayName = "Aarti",
        bankVerifiedName = "AARTI SHARMA",
        upiId = "9599271146@ybl",
        avatarColorHex = 0xFFE65100,
    ),
    ContactEntity(
        mobileNumber = "7460901633",
        displayName = "Aarzoo Appuu",
        bankVerifiedName = "AARZOO BEGUM",
        upiId = "7460901633@ibl",
        avatarColorHex = 0xFFB06D3B,
    ),
    ContactEntity(
        mobileNumber = "9334359488",
        displayName = "Aasiya Appi",
        bankVerifiedName = "AASIYA PARVEEN",
        upiId = "9334359488@ybl",
        avatarColorHex = 0xFF62728F,
    ),
    ContactEntity(
        mobileNumber = "9454101368",
        displayName = "AYMAN",
        bankVerifiedName = "AYMAN SIDDIQUI",
        upiId = "9454101368@axl",
        avatarColorHex = 0xFF388E3C,
    ),
    ContactEntity(
        mobileNumber = "8601063227",
        displayName = "Ibbu",
        bankVerifiedName = "IBRAHIM KHAN",
        upiId = "8601063227@ybl",
        avatarColorHex = 0xFF1565C0,
    ),
    ContactEntity(
        mobileNumber = "9811442255",
        displayName = "Adil 2",
        bankVerifiedName = "MOHD ADIL ANSARI",
        upiId = "9811442255@ybl",
        avatarColorHex = 0xFF7B1FA2,
    ),
    ContactEntity(
        mobileNumber = "9876543210",
        displayName = "Rohan Gupta",
        bankVerifiedName = "ROHAN KUMAR GUPTA",
        upiId = "9876543210@ibl",
        avatarColorHex = 0xFF00838F,
    ),
)
