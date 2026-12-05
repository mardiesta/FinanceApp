package com.example.financeapp.data

import android.content.Context
import androidx.room3.Room
import androidx.sqlite.driver.AndroidSQLiteDriver

internal object DatabaseProvider {
    private const val DATABASE_NAME = "finance.db"

    @Volatile
    private var instance: AppDatabase? = null

    @Volatile
    private var repositoryInstance: MviTransactionRepository? = null

    fun repository(context: Context): MviTransactionRepository = repositoryInstance ?: synchronized(this) {
        repositoryInstance ?: MviTransactionRepository(get(context).transactionDao()).also { repositoryInstance = it }
    }

    fun get(context: Context): AppDatabase = instance ?: synchronized(this) {
        instance ?: Room.databaseBuilder<AppDatabase>(context.applicationContext, DATABASE_NAME)
            .setDriver(AndroidSQLiteDriver())
            .addMigrations(MIGRATION_1_2)
            .build()
            .also { instance = it }
    }
}
