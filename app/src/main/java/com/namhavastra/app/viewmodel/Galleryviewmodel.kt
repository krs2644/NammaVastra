package com.namhavastra.app.viewmodel

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.namhavastra.app.model.Saree
import com.namhavastra.app.repository.FirestoreRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class GalleryUiState(
    val sarees: List<Saree> = emptyList(),
    val isLoading: Boolean = false,
    val isUploading: Boolean = false,
    val errorMessage: String? = null,
    val uploadSuccess: Boolean = false
)

class GalleryViewModel(
    private val repository: FirestoreRepository = FirestoreRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(GalleryUiState(isLoading = true))
    val uiState: StateFlow<GalleryUiState> = _uiState.asStateFlow()

    init {
        observeSarees()
    }

    private fun observeSarees() {
        viewModelScope.launch {
            repository.getSareesFlow().collect { sarees ->
                _uiState.value = _uiState.value.copy(
                    sarees = sarees,
                    isLoading = false
                )
            }
        }
    }

    fun uploadSaree(saree: Saree, imageUri: Uri) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isUploading = true, errorMessage = null, uploadSuccess = false)
            val result = repository.uploadSaree(saree, imageUri)
            _uiState.value = if (result.isSuccess) {
                _uiState.value.copy(isUploading = false, uploadSuccess = true)
            } else {
                _uiState.value.copy(
                    isUploading = false,
                    errorMessage = result.exceptionOrNull()?.message ?: "Upload failed"
                )
            }
        }
    }

    fun deleteSaree(sareeId: String) {
        viewModelScope.launch {
            val result = repository.deleteSaree(sareeId)
            if (result.isFailure) {
                _uiState.value = _uiState.value.copy(
                    errorMessage = result.exceptionOrNull()?.message ?: "Delete failed"
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(errorMessage = null)
    }

    fun clearUploadSuccess() {
        _uiState.value = _uiState.value.copy(uploadSuccess = false)
    }
}