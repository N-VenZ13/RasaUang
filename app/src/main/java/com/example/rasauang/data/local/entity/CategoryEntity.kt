package com.example.rasauang.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.rasauang.data.local.model.TransactionType

@Entity(tableName = "categories")
data class CategoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val icon: String,
    val color: Int,
    val type: TransactionType
)