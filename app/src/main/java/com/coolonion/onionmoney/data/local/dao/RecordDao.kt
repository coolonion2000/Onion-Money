package com.coolonion.onionmoney.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import com.coolonion.onionmoney.data.local.entity.RecordEntity
import kotlinx.coroutines.flow.Flow
import java.util.Date

@Dao
interface RecordDao {
    @Query("SELECT * FROM records ORDER BY date DESC")
    fun getAllRecords(): Flow<List<RecordEntity>>

    @Query("SELECT * FROM records WHERE date BETWEEN :startDate AND :endDate ORDER BY date DESC")
    fun getRecordsByDateRange(startDate: Date, endDate: Date): Flow<List<RecordEntity>>

    @Insert
    suspend fun insertRecord(record: RecordEntity)

    @Update
    suspend fun updateRecord(record: RecordEntity)

    @Delete
    suspend fun deleteRecord(record: RecordEntity)
    
    @Query("SELECT SUM(amount) FROM records WHERE type = 'income' AND date BETWEEN :startDate AND :endDate")
    fun getTotalIncome(startDate: Date, endDate: Date): Flow<Double?>
    
    @Query("SELECT SUM(amount) FROM records WHERE type = 'expense' AND date BETWEEN :startDate AND :endDate")
    fun getTotalExpense(startDate: Date, endDate: Date): Flow<Double?>
}
