package com.example.rasauang.data.local

import androidx.room.TypeConverter
import com.example.rasauang.data.local.model.TransactionMood
import com.example.rasauang.data.local.model.TransactionType

class Converters {
    @TypeConverter
    fun fromTransactionType(value: TransactionType): String = value.name
    @TypeConverter
    fun toTransactionType(value: String): TransactionType = TransactionType.valueOf(value)

    @TypeConverter
    fun fromTransactionMood(value: TransactionMood): String = value.name
    @TypeConverter
    fun toTransactionMood(value: String): TransactionMood = TransactionMood.valueOf(value)
}