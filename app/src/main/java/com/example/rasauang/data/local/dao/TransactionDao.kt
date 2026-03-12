package com.example.rasauang.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.rasauang.data.local.entity.TransactionEntity
import com.example.rasauang.data.local.model.CategoryStat
import com.example.rasauang.data.local.model.MoodStat
import com.example.rasauang.data.local.model.TransactionType
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(transaction: TransactionEntity)

    @Update
    suspend fun updateTransaction(transaction: TransactionEntity)

    @Delete
    suspend fun deleteTransaction(transaction: TransactionEntity)

    @Query("SELECT * FROM transactions ORDER BY date DESC")
    fun getAllTransactions(): Flow<List<TransactionEntity>>

    @Query("SELECT * FROM transactions WHERE date BETWEEN :startDate AND :endDate ORDER BY date DESC")
    fun getTransactionsByDateRange(startDate: Long, endDate: Long): Flow<List<TransactionEntity>>

    @Query("SELECT SUM(amount) FROM transactions WHERE type = :type")
    fun getTotalAmountByType(type: TransactionType): Flow<Long?>

    // Query Insight Mood
    @Query("""
        SELECT mood, SUM(amount) as totalAmount, COUNT(id) as count 
        FROM transactions 
        WHERE type = 'EXPENSE' 
        GROUP BY mood 
        ORDER BY totalAmount DESC
    """)
    fun getExpenseStatsByMood(): Flow<List<MoodStat>>

    // Query Insight Kategori
    @Query("""
        SELECT categoryId, SUM(amount) as totalAmount 
        FROM transactions 
        WHERE type = 'EXPENSE' AND date BETWEEN :startDate AND :endDate
        GROUP BY categoryId 
        ORDER BY totalAmount DESC
    """)
    fun getExpenseStatsByCategory(startDate: Long, endDate: Long): Flow<List<CategoryStat>>
}