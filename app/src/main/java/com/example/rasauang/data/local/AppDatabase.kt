package com.example.rasauang.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.rasauang.data.local.dao.CategoryDao
import com.example.rasauang.data.local.dao.TransactionDao
import com.example.rasauang.data.local.entity.CategoryEntity
import com.example.rasauang.data.local.entity.TransactionEntity

@Database(
    entities = [TransactionEntity::class, CategoryEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun transactionDao(): TransactionDao
    abstract fun categoryDao(): CategoryDao
}