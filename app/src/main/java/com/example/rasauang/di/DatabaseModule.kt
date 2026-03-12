package com.example.rasauang.di

import android.content.Context
import androidx.room.Room
import com.example.rasauang.data.local.AppDatabase
import com.example.rasauang.data.local.dao.CategoryDao
import com.example.rasauang.data.local.dao.TransactionDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    // 1. Menyediakan (Provide) Database Utama
    @Provides
    @Singleton // Hanya dibuat 1 kali (Singleton) agar hemat RAM
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "rasa_uang_db" // Nama file database di HP user
        ).build()
    }

    // 2. Menyediakan TransactionDao
    @Provides
    @Singleton
    fun provideTransactionDao(database: AppDatabase): TransactionDao {
        return database.transactionDao()
    }

    // 3. Menyediakan CategoryDao
    @Provides
    @Singleton
    fun provideCategoryDao(database: AppDatabase): CategoryDao {
        return database.categoryDao()
    }
}