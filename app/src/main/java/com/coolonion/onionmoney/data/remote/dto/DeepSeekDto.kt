package com.coolonion.onionmoney.data.remote.dto

import com.google.gson.annotations.SerializedName

data class ChatRequest(
    val model: String = "deepseek-chat",
    val messages: List<Message>,
    val temperature: Double = 0.1,
    @SerializedName("max_tokens") val maxTokens: Int = 150,
    @SerializedName("response_format") val responseFormat: ResponseFormat = ResponseFormat(type = "json_object")
)

data class Message(
    val role: String,
    val content: String
)

data class ResponseFormat(
    val type: String
)

data class ChatResponse(
    val id: String,
    val choices: List<Choice>,
    val created: Long,
    val model: String
)

data class Choice(
    val index: Int,
    val message: Message,
    @SerializedName("finish_reason") val finishReason: String
)
