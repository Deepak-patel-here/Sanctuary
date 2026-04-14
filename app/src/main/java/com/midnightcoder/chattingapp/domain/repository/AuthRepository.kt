package com.midnightcoder.chattingapp.domain.repository

import com.google.firebase.auth.FirebaseUser

interface AuthRepository {
    fun createAccount(
        email: String,
        password: String,
        name:String,
        onComplete :(Boolean,String?) -> Unit
    )

    fun login(
        email: String,
        password: String,
        onComplete :(Boolean,String?) -> Unit
    )

    fun logout(onComplete: () -> Unit)

    fun getCurrentUser(): FirebaseUser?

}
