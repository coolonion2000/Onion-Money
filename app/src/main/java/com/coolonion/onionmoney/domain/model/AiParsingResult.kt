package com.coolonion.onionmoney.domain.model

import java.util.Date

data class AiParsingResult(
    val amount: Double,
    val category: String,
    val merchant: String?,
    val date: Date,
    val type: String // "expense" or "income"
)
