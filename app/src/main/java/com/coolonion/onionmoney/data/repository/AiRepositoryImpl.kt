package com.coolonion.onionmoney.data.repository

import com.coolonion.onionmoney.data.local.dao.AiConfigDao
import com.coolonion.onionmoney.data.local.entity.AiApiConfigEntity
import com.coolonion.onionmoney.data.remote.DeepSeekApi
import com.coolonion.onionmoney.data.remote.dto.ChatRequest
import com.coolonion.onionmoney.data.remote.dto.Message
import com.coolonion.onionmoney.domain.model.AiParsingResult
import com.coolonion.onionmoney.domain.repository.AiRepository
import com.google.gson.Gson
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

class AiRepositoryImpl @Inject constructor(
    private val api: DeepSeekApi,
    private val configDao: AiConfigDao
) : AiRepository {

    private val gson = Gson()
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())

    override suspend fun parseTransaction(input: String): Result<AiParsingResult> {
        val config = configDao.getAiConfig().first()
            ?: return Result.failure(Exception("API Key not configured"))

        if (config.apiKey.isBlank()) {
            return Result.failure(Exception("API Key is empty"))
        }

        val prompt = """
            You are a smart expense tracker assistant. Extract the following information from the user's input:
            1. Amount (number)
            2. Category (e.g., Food, Transport, Shopping, Salary, etc.)
            3. Merchant (store name or source)
            4. Date (YYYY-MM-DD format, default to today if not specified)
            5. Type (either 'expense' or 'income')
            
            Return ONLY a valid JSON object with keys: "amount", "category", "merchant", "date", "type".
            Do not include any other text or markdown formatting.
        """.trimIndent()

        val request = ChatRequest(
            messages = listOf(
                Message(role = "system", content = prompt),
                Message(role = "user", content = input)
            )
        )

        return try {
            val response = api.chatCompletion("Bearer ${config.apiKey}", request)
            if (response.isSuccessful) {
                val content = response.body()?.choices?.firstOrNull()?.message?.content
                    ?: return Result.failure(Exception("Empty response from AI"))
                
                // Clean up potential markdown code blocks
                val jsonString = content.replace("```json", "").replace("```", "").trim()
                
                try {
                    val parsed = gson.fromJson(jsonString, Map::class.java)
                    
                    val amount = (parsed["amount"] as? Number)?.toDouble() ?: 0.0
                    val category = parsed["category"] as? String ?: "Uncategorized"
                    val merchant = parsed["merchant"] as? String
                    val dateStr = parsed["date"] as? String
                    val type = parsed["type"] as? String ?: "expense"
                    
                    val date = dateStr?.let { 
                        try { dateFormat.parse(it) } catch (e: Exception) { Date() }
                    } ?: Date()

                    Result.success(
                        AiParsingResult(
                            amount = amount,
                            category = category,
                            merchant = merchant,
                            date = date,
                            type = type
                        )
                    )
                } catch (e: Exception) {
                    Result.failure(Exception("Failed to parse JSON: ${e.message}"))
                }
            } else {
                Result.failure(Exception("API Error: ${response.code()} ${response.message()}"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    override fun isConfigured(): Flow<Boolean> {
        return configDao.getAiConfig().map { it != null && it.apiKey.isNotBlank() }
    }

    override suspend fun updateApiKey(apiKey: String) {
        val existing = configDao.getAiConfig().first()
        if (existing != null) {
            configDao.updateAiConfig(existing.copy(apiKey = apiKey))
        } else {
            configDao.insertAiConfig(AiApiConfigEntity(apiKey = apiKey))
        }
    }
}
