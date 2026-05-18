package com.namhavastra.app.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.namhavastra.app.model.TrendItem
import com.namhavastra.app.repository.FirestoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class TrendUiState(
    val trends: List<TrendItem> = emptyList(),
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
    val selectedCategory: String = "All"
)

class TrendViewModel(
    private val repository: FirestoreRepository = FirestoreRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(TrendUiState(isLoading = true))
    val uiState: StateFlow<TrendUiState> = _uiState.asStateFlow()

    // All trend categories available for filtering
    val categories = listOf("All", "Pastel", "Earth Tones", "Monotone", "Vibrant", "Traditional")

    init {
        observeTrends()
    }

    private fun observeTrends() {
        viewModelScope.launch {
            repository.getTrendsFlow().collect { trends ->
                _uiState.value = _uiState.value.copy(
                    trends = trends,
                    isLoading = false
                )
            }
        }
    }

    fun selectCategory(category: String) {
        _uiState.value = _uiState.value.copy(selectedCategory = category)
    }

    /**
     * Returns trends filtered by the selected category.
     * If "All" is selected, returns all trends.
     */
    fun filteredTrends(): List<TrendItem> {
        val state = _uiState.value
        return if (state.selectedCategory == "All") {
            state.trends
        } else {
            state.trends.filter { it.category == state.selectedCategory }
        }
    }

    fun seedTrendsIfEmpty() {
        viewModelScope.launch {
            if (_uiState.value.trends.isEmpty()) {
                repository.seedTrends()
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }
}