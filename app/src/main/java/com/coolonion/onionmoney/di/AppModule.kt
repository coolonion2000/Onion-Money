package com.coolonion.onionmoney.di

import android.app.Application
import androidx.room.Room
import com.coolonion.onionmoney.data.local.AppDatabase
import com.coolonion.onionmoney.data.local.dao.AiConfigDao
import com.coolonion.onionmoney.data.local.dao.RecordDao
import com.coolonion.onionmoney.data.remote.DeepSeekApi
import com.coolonion.onionmoney.data.repository.AiRepositoryImpl
import com.coolonion.onionmoney.data.repository.RecordRepositoryImpl
import com.coolonion.onionmoney.domain.repository.AiRepository
import com.coolonion.onionmoney.domain.repository.RecordRepository
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAppDatabase(app: Application): AppDatabase {
        return Room.databaseBuilder(
            app,
            AppDatabase::class.java,
            "onion_money_db"
        ).build()
    }

    @Provides
    @Singleton
    fun provideRecordDao(db: AppDatabase): RecordDao {
        return db.recordDao()
    }

    @Provides
    @Singleton
    fun provideAiConfigDao(db: AppDatabase): AiConfigDao {
        return db.aiConfigDao()
    }

    @Provides
    @Singleton
    fun provideDeepSeekApi(): DeepSeekApi {
        val logging = HttpLoggingInterceptor()
        logging.setLevel(HttpLoggingInterceptor.Level.BODY)
        val client = OkHttpClient.Builder()
            .addInterceptor(logging)
            .build()

        return Retrofit.Builder()
            .baseUrl("https://api.deepseek.com/v1/") // Base URL must end in /
            .addConverterFactory(GsonConverterFactory.create())
            .client(client)
            .build()
            .create(DeepSeekApi::class.java)
    }

    @Provides
    @Singleton
    fun provideRecordRepository(dao: RecordDao): RecordRepository {
        return RecordRepositoryImpl(dao)
    }

    @Provides
    @Singleton
    fun provideAiRepository(api: DeepSeekApi, configDao: AiConfigDao): AiRepository {
        return AiRepositoryImpl(api, configDao)
    }
}
