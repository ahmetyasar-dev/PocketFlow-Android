package com.ahmetyasar.pocketflow.data.local.database

import android.content.Context
import androidx.room.Room

object DatabaseProvider {

    @Volatile
    private var INSTANCE: PocketFlowDatabase? = null

    fun getDatabase(context: Context): PocketFlowDatabase {
        return INSTANCE ?: synchronized(this) {
            val instance = Room.databaseBuilder(
                context.applicationContext,
                PocketFlowDatabase::class.java,
                "pocketflow_database"
            ).build()

            INSTANCE = instance
            instance
        }
    }
}