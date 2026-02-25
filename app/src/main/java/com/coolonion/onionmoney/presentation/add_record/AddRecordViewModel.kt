package com.coolonion.onionmoney.presentation.add_record

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.coolonion.onionmoney.domain.model.AiParsingResult
import com.coolonion.onionmoney.domain.repository.AiRepository
import com.coolonion.onionmoney.domain.repository.RecordRepository
import com.coolonion.onionmoney.data.local.entity.RecordEntity
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.Date
import javax.inject.Inject

data class AddRecordState(
    val isLoading: Boolean = false,
    val error: String? = null,
    val parsedResult: AiParsingResult? = null,
    val successMessage: String? = null
)

@HiltViewModel
class AddRecordViewModel @Inject constructor(
    private val aiRepository: AiRepository,
    private val recordRepository: RecordRepository
) : ViewModel() {

    private val _state = MutableStateFlow(AddRecordState())
    val state: StateFlow<AddRecordState> = _state.asStateFlow()

    var input by mutableStateOf("")
        private set

    fun onInputChange(newValue: String) {
        input = newValue
    }

    fun onParseClick() {
        if (input.isBlank()) return

        viewModelScope.launch {
            _state.value = _state.value.copy(isLoading = true, error = null, successMessage = null)
            val result = aiRepository.parseTransaction(input)
            
            result.onSuccess { parsingResult ->
                _state.value = _state.value.copy(
                    isLoading = false,
                    parsedResult = parsingResult
                )
            }.onFailure { exception ->
                _state.value = _state.value.copy(
                    isLoading = false,
                    error = exception.message ?: "Unknown error"
                )
            }
        }
    }

    fun onConfirmClick() {
        val result = state.value.parsedResult ?: return
        
        viewModelScope.launch {
            try {
                recordRepository.insertRecord(
                    RecordEntity(
                        amount = result.amount,
                        category = result.category,
                        description = result.category, // Use category as description if none provided
                        merchant = result.merchant,
                        date = result.date,
                        type = result.type,
                        aiRawInput = input
                    )
                )
                _state.value = _state.value.copy(
                    successMessage = "Record saved successfully!",
                    parsedResult = null
                )
                input = ""
            } catch (e: Exception) {
                _state.value = _state.value.copy(
                    error = "Failed to save record: ${e.message}"
                )
            }
        }
    }
    
    fun onClearError() {
        _state.value = _state.value.copy(error = null)
    }
    
    fun onClearSuccess() {
        _state.value = _state.value.copy(successMessage = null)
    }
}
