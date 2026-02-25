package com.coolonion.onionmoney.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.coolonion.onionmoney.data.local.dao.AiConfigDao
import com.coolonion.onionmoney.data.local.dao.RecordDao
import com.coolonion.onionmoney.data.local.entity.AiApiConfigEntity
import com.coolonion.onionmoney.data.local.entity.RecordEntity

@Database(
    entities = [RecordEntity::class, AiApiConfigEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun recordDao(): RecordDao
    abstract fun aiConfigDao(): AiConfigDao
}
