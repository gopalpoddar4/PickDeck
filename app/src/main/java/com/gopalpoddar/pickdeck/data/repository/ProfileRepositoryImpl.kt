package com.gopalpoddar.pickdeck.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.gopalpoddar.pickdeck.domain.models.UserProfile
import com.gopalpoddar.pickdeck.domain.repository.ProfileRepository
import kotlinx.coroutines.tasks.await

class ProfileRepositoryImpl(
    private val firebaseDatabase: FirebaseDatabase,
    private val firebaseAuth: FirebaseAuth
): ProfileRepository {

    override suspend fun getUserProfile(): Result<UserProfile> {
        return try {
            val uid = firebaseAuth.currentUser?.uid ?: return Result.failure(Exception("User not logged in"))

            val snapshot = firebaseDatabase.getReference("users")
                .child(uid)
                .child("profile")
                .get()
                .await()

            val profileData = snapshot.getValue(UserProfile::class.java)
                ?:return Result.failure(Exception("Profile not found"))

            Result.success(profileData)

        }catch (e: Exception){
            Result.failure(e)
        }

    }

    override fun logout() {
        firebaseAuth.signOut()
    }
}