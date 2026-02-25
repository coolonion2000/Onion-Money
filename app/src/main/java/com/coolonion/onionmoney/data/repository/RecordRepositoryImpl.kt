package com.coolonion.onionmoney.data.repository

import com.coolonion.onionmoney.data.local.dao.RecordDao
import com.coolonion.onionmoney.data.local.entity.RecordEntity
import com.coolonion.onionmoney.domain.repository.RecordRepository
import kotlinx.coroutines.flow.Flow
import java.util.Date
import javax.inject.Inject

class RecordRepositoryImpl @Inject constructor(
    private val dao: RecordDao
) : RecordRepository {
    override fun getAllRecords(): Flow<List<RecordEntity>> = dao.getAllRecords()

    override fun getRecordsByDateRange(startDate: Date, endDate: Date): Flow<List<RecordEntity>> =
        dao.getRecordsByDateRange(startDate, endDate)

    override suspend fun insertRecord(record: RecordEntity) = dao.insertRecord(record)

    override suspend fun updateRecord(record: RecordEntity) = dao.updateRecord(record)

    override suspend fun deleteRecord(record: RecordEntity) = dao.deleteRecord(record)
    
    override fun getTotalIncome(startDate: Date, endDate: Date): Flow<Double?> =
        dao.getTotalIncome(startDate, endDate)

    override fun getTotalExpense(startDate: Date, endDate: Date): Flow<Double?> =
        dao.getTotalExpense(startDate, endDate)
}
