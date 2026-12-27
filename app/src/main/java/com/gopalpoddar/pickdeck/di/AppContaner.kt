package com.gopalpoddar.pickdeck.di

import android.content.Context
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.gopalpoddar.pickdeck.data.repository.AuthRepositoryImpl
import com.gopalpoddar.pickdeck.domain.repository.AuthRepository

class AppContainer(context: Context) {

    private val appContext = context.applicationContext

    private val firebaseDatabase: FirebaseDatabase by lazy {
        FirebaseDatabase.getInstance()
    }

    private val firebaseAuth: FirebaseAuth by lazy {
        FirebaseAuth.getInstance()
    }
    
    val authRepeatable: AuthRepository by lazy {
        AuthRepositoryImpl(firebaseAuth,firebaseDatabase)
    }
}