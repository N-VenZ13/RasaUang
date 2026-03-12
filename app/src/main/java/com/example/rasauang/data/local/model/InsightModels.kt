package com.example.rasauang.data.local.model

data class MoodStat(
    val mood: TransactionMood,
    val totalAmount: Long,
    val count: Int
)

data class CategoryStat(
    val categoryId: Int?,
    val totalAmount: Long
)