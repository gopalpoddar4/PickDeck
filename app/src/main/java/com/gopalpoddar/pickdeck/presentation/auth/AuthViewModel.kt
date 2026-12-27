package com.gopalpoddar.pickdeck.presentation.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gopalpoddar.pickdeck.domain.repository.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class AuthViewModel(
    private val authRepository: AuthRepository
): ViewModel() {
    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    fun signInWithGoogleToken(idToken: String){
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            val result = authRepository.signInWithGoogle(idToken)
            result.onSuccess {
                _uiState.update { it.copy(isLoading = false, isSuccess = true) }
            }.onFailure { error->
                _uiState.update { it.copy(
                    isLoading = false,
                    errorMessage = error.localizedMessage?:"Sign-in failed"
                ) }
            }
        }
    }

    fun setError(message: String){
        _uiState.update { it.copy(isLoading = false, errorMessage = message) }
    }

    fun clearError(){
        _uiState.update { it.copy(errorMessage = null) }
    }
}

