package com.example.rasauang.data.repository

import com.example.rasauang.data.local.dao.CategoryDao
import com.example.rasauang.data.local.dao.TransactionDao
import com.example.rasauang.data.local.entity.CategoryEntity
import com.example.rasauang.data.local.entity.TransactionEntity
import com.example.rasauang.data.local.model.CategoryStat
import com.example.rasauang.data.local.model.MoodStat
import com.example.rasauang.data.local.model.TransactionType
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TransactionRepositoryImpl @Inject constructor(
    private val transactionDao: TransactionDao,
    private val categoryDao: CategoryDao
) : TransactionRepository {

    override fun getAllTransactions(): Flow<List<TransactionEntity>> =
        transactionDao.getAllTransactions()

    override fun getTransactionsByDateRange(startDate: Long, endDate: Long): Flow<List<TransactionEntity>> =
        transactionDao.getTransactionsByDateRange(startDate, endDate)

    override suspend fun insertTransaction(transaction: TransactionEntity) {
        transactionDao.insertTransaction(transaction)
    }

    override suspend fun updateTransaction(transaction: TransactionEntity) {
        transactionDao.updateTransaction(transaction)
    }

    override suspend fun deleteTransaction(transaction: TransactionEntity) {
        transactionDao.deleteTransaction(transaction)
    }

    // 🔥 Trik Pro: Gunakan .map { it ?: 0L } agar kalau database kosong, return 0 bukan null
    override fun getTotalIncome(): Flow<Long> =
        transactionDao.getTotalAmountByType(TransactionType.INCOME).map { it ?: 0L }

    override fun getTotalExpense(): Flow<Long> =
        transactionDao.getTotalAmountByType(TransactionType.EXPENSE).map { it ?: 0L }

    override fun getExpenseStatsByMood(): Flow<List<MoodStat>> =
        transactionDao.getExpenseStatsByMood()

    override fun getExpenseStatsByCategory(startDate: Long, endDate: Long): Flow<List<CategoryStat>> =
        transactionDao.getExpenseStatsByCategory(startDate, endDate)

    override fun getAllCategories(): Flow<List<CategoryEntity>> =
        categoryDao.getAllCategories()

    override suspend fun insertCategory(category: CategoryEntity) {
        categoryDao.insertCategory(category)
    }

    override suspend fun deleteCategory(category: CategoryEntity) {
        categoryDao.deleteCategory(category)
    }

    override suspend fun insertInitialCategories(categories: List<CategoryEntity>) {
        categoryDao.insertAll(categories)
    }
}