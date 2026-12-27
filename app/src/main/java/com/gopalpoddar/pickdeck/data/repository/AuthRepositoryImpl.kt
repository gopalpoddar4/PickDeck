package com.gopalpoddar.pickdeck.data.repository

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.database.FirebaseDatabase
import com.gopalpoddar.pickdeck.domain.repository.AuthRepository
import kotlinx.coroutines.tasks.await

class AuthRepositoryImpl(
    private val auth: FirebaseAuth,
    private val database: FirebaseDatabase
): AuthRepository {

    override val currentUser: FirebaseUser?
        get() = auth.currentUser

    override suspend fun signInWithGoogle(idToken: String): Result<FirebaseUser> {
         return try {
             val credential = GoogleAuthProvider.getCredential(idToken, null)
             val result = auth.signInWithCredential(credential).await()
             val user = result.user ?: return Result.failure(Exception("User is null"))

             // Realtime DB me profile node save/update karo
             val profileData = mapOf(
                 "uid" to user.uid,
                 "name" to (user.displayName ?: ""),
                 "email" to (user.email ?: ""),
                 "photoUrl" to (user.photoUrl?.toString() ?: "")
             )
             database.getReference("users")
                 .child(user.uid)
                 .child("profile")
                 .updateChildren(profileData)
                 .await()
             Result.success(user)
         }catch (e: Exception){
             Result.failure(e)
         }
    }

    override fun signOut() {
        auth.signOut()
    }
}