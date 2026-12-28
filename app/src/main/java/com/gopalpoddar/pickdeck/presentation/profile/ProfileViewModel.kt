package com.gopalpoddar.pickdeck.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.gopalpoddar.pickdeck.domain.repository.ProfileRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProfileViewModel(
    private val profileRepository: ProfileRepository
): ViewModel() {
    private val _uiState = MutableStateFlow(ProfileUiState())
    val uiState: StateFlow<ProfileUiState> = _uiState.asStateFlow()

    init {
      loadProfile()
    }

    fun loadProfile(){
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            val result = profileRepository.getUserProfile()
            result.onSuccess { profile ->
                _uiState.update { it.copy(isLoading = false, userProfile = profile) }
            }.onFailure { error->
                _uiState.update { it.copy(isLoading = false, errorMessage = error.localizedMessage?:"Something went wrong") }
            }
        }
    }

    fun logout(){
        profileRepository.logout()
        _uiState.update { it.copy(isLoading = false, isLoggedOut = true) }
    }
}