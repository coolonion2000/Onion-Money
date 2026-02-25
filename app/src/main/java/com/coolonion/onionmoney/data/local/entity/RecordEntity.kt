package com.coolonion.onionmoney.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "records")
data class RecordEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val amount: Double,
    val description: String?,
    val date: Date,
    val merchant: String?,
    val type: String, // "expense" or "income"
    val category: String, // Storing category directly here for simplicity as per PRD flow
    val aiRawInput: String?,
    val createdAt: Date = Date(),
    val updatedAt: Date = Date()
)
