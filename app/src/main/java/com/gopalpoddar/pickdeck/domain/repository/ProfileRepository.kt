package com.gopalpoddar.pickdeck.domain.repository

import com.gopalpoddar.pickdeck.domain.models.UserProfile

interface ProfileRepository {
    suspend fun getUserProfile(): Result<UserProfile>
    fun logout()
}