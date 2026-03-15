package com.ahmetyasar.pocketflow.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.ahmetyasar.pocketflow.data.local.dao.TransactionDao
import com.ahmetyasar.pocketflow.data.local.entity.TransactionEntity

@Database(
    entities = [TransactionEntity::class],
    version = 1,
    exportSchema = false
)
abstract class PocketFlowDatabase : RoomDatabase() {

    abstract fun transactionDao(): TransactionDao
}