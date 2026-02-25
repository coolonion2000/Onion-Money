package com.coolonion.onionmoney.domain.repository

import com.coolonion.onionmoney.data.local.entity.RecordEntity
import kotlinx.coroutines.flow.Flow
import java.util.Date

interface RecordRepository {
    fun getAllRecords(): Flow<List<RecordEntity>>
    fun getRecordsByDateRange(startDate: Date, endDate: Date): Flow<List<RecordEntity>>
    suspend fun insertRecord(record: RecordEntity)
    suspend fun updateRecord(record: RecordEntity)
    suspend fun deleteRecord(record: RecordEntity)
    fun getTotalIncome(startDate: Date, endDate: Date): Flow<Double?>
    fun getTotalExpense(startDate: Date, endDate: Date): Flow<Double?>
}
