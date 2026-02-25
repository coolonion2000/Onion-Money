package com.coolonion.onionmoney.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "ai_api_configs")
data class AiApiConfigEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val apiKey: String,
    val apiUrl: String = "https://api.deepseek.com/v1",
    val modelName: String = "deepseek-chat",
    val isActive: Boolean = true,
    val lastTested: Date? = null
)
