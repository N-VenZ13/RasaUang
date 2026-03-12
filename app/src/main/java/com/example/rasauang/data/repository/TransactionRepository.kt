package com.example.rasauang.data.repository

import com.example.rasauang.data.local.entity.CategoryEntity
import com.example.rasauang.data.local.entity.TransactionEntity
import com.example.rasauang.data.local.model.CategoryStat
import com.example.rasauang.data.local.model.MoodStat
import kotlinx.coroutines.flow.Flow

interface TransactionRepository {
    // --- TRANSAKSI ---
    fun getAllTransactions(): Flow<List<TransactionEntity>>
    fun getTransactionsByDateRange(startDate: Long, endDate: Long): Flow<List<TransactionEntity>>
    suspend fun insertTransaction(transaction: TransactionEntity)
    suspend fun updateTransaction(transaction: TransactionEntity)
    suspend fun deleteTransaction(transaction: TransactionEntity)

    // --- INSIGHTS & STATS ---
    fun getTotalIncome(): Flow<Long>
    fun getTotalExpense(): Flow<Long>
    fun getExpenseStatsByMood(): Flow<List<MoodStat>>
    fun getExpenseStatsByCategory(startDate: Long, endDate: Long): Flow<List<CategoryStat>>

    // --- KATEGORI ---
    fun getAllCategories(): Flow<List<CategoryEntity>>
    suspend fun insertCategory(category: CategoryEntity)
    suspend fun deleteCategory(category: CategoryEntity)
    suspend fun insertInitialCategories(categories: List<CategoryEntity>)
}