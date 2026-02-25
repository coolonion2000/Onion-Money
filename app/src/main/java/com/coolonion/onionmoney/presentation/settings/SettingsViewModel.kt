package com.coolonion.onionmoney.presentation.settings

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.coolonion.onionmoney.data.local.dao.AiConfigDao
import com.coolonion.onionmoney.data.local.entity.AiApiConfigEntity
import com.coolonion.onionmoney.data.local.entity.RecordEntity
import com.coolonion.onionmoney.domain.repository.RecordRepository
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import java.io.InputStream
import java.io.OutputStream
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val aiConfigDao: AiConfigDao,
    private val recordRepository: RecordRepository
) : ViewModel() {

    var apiKey by mutableStateOf("")
        private set

    var backupStatus by mutableStateOf<String?>(null)
        private set

    init {
        viewModelScope.launch {
            val config = aiConfigDao.getAiConfig().firstOrNull()
            apiKey = config?.apiKey ?: ""
        }
    }

    fun onApiKeyChange(newValue: String) {
        apiKey = newValue
    }

    fun saveApiKey() {
        viewModelScope.launch {
            val existing = aiConfigDao.getAiConfig().firstOrNull()
            if (existing != null) {
                aiConfigDao.updateAiConfig(existing.copy(apiKey = apiKey))
            } else {
                aiConfigDao.insertAiConfig(AiApiConfigEntity(apiKey = apiKey))
            }
            backupStatus = "API Key saved"
        }
    }

    fun exportData(outputStream: OutputStream) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val records = recordRepository.getAllRecords().first()
                val json = Gson().toJson(records)
                outputStream.use { it.write(json.toByteArray()) }
                withContext(Dispatchers.Main) {
                    backupStatus = "Backup successful: ${records.size} records"
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    backupStatus = "Backup failed: ${e.message}"
                }
            }
        }
    }

    fun importData(inputStream: InputStream) {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                val json = inputStream.bufferedReader().use { it.readText() }
                val type = object : TypeToken<List<RecordEntity>>() {}.type
                val records: List<RecordEntity> = Gson().fromJson(json, type)
                
                records.forEach { record ->
                    // Reset ID to 0 to let Room auto-generate new IDs or handle conflicts
                    recordRepository.insertRecord(record.copy(id = 0))
                }
                
                withContext(Dispatchers.Main) {
                    backupStatus = "Restore successful: ${records.size} records imported"
                }
            } catch (e: Exception) {
                withContext(Dispatchers.Main) {
                    backupStatus = "Restore failed: ${e.message}"
                }
            }
        }
    }
    
    fun clearStatus() {
        backupStatus = null
    }
}
