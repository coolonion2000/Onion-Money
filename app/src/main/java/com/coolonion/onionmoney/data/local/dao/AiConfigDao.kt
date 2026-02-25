package com.coolonion.onionmoney.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.coolonion.onionmoney.data.local.entity.AiApiConfigEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface AiConfigDao {
    @Query("SELECT * FROM ai_api_configs LIMIT 1")
    fun getAiConfig(): Flow<AiApiConfigEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAiConfig(config: AiApiConfigEntity)
    
    @Update
    suspend fun updateAiConfig(config: AiApiConfigEntity)
}
