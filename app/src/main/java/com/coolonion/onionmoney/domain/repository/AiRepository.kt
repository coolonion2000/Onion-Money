package com.coolonion.onionmoney.domain.repository

import com.coolonion.onionmoney.domain.model.AiParsingResult
import kotlinx.coroutines.flow.Flow

interface AiRepository {
    suspend fun parseTransaction(input: String): Result<AiParsingResult>
    fun isConfigured(): Flow<Boolean>
    suspend fun updateApiKey(apiKey: String)
}
