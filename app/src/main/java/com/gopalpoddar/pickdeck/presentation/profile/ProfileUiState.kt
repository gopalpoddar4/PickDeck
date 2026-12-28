package com.gopalpoddar.pickdeck.presentation.profile

import com.gopalpoddar.pickdeck.domain.models.UserProfile

data class ProfileUiState(
    val isLoading: Boolean = false,
    val userProfile: UserProfile? = null,
    val errorMessage: String? = null,
    val isLoggedOut: Boolean = false
)
