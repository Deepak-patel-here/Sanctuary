package com.midnightcoder.chattingapp.data.remote.repoimpl

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.midnightcoder.chattingapp.data.remote.model.User
import com.midnightcoder.chattingapp.domain.constant.usersConstant
import com.midnightcoder.chattingapp.domain.repository.AuthRepository
import javax.inject.Inject

class AuthRepoImpl @Inject constructor(
    val firebaseAuth: FirebaseAuth,
    val firebaseFirestore: FirebaseFirestore
) : AuthRepository {
    override fun createAccount(
        email: String,
        password: String,
        name: String,
        onComplete: (Boolean, String?) -> Unit
    ) {
        firebaseAuth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener(
                {
                    if (it.isSuccessful) {
                        val currentUser = firebaseAuth.currentUser

                        currentUser?.sendEmailVerification()
                            ?.addOnCompleteListener { verifyTask ->
                                if (verifyTask.isSuccessful) {
                                    onComplete(true, "Verification email sent successfully.")
                                } else {
                                    onComplete(false, verifyTask.exception?.message)
                                }
                            }

                    } else {
                        onComplete(false, it.exception?.message)
                    }
                }
            )
    }

    override fun login(
        email: String,
        password: String,
        onComplete: (Boolean, String?) -> Unit
    ) {
        firebaseAuth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener { task ->

                if (task.isSuccessful) {

                    val currentUser = firebaseAuth.currentUser ?: return@addOnCompleteListener

                    currentUser.reload().addOnCompleteListener {

                        if (currentUser.isEmailVerified) {

                            val userId = currentUser.uid
                            val docRef = firebaseFirestore.collection(usersConstant).document(userId)

                            docRef.get().addOnSuccessListener { document ->

                                if (!document.exists()) {

                                    val user = User(
                                        userId = userId,
                                        email = email,
                                        name = ""
                                    )

                                    docRef.set(user)
                                }

                                onComplete(true, null)

                            }.addOnFailureListener {
                                onComplete(false, it.message)
                            }

                        } else {
                            firebaseAuth.signOut()
                            onComplete(false, "Please verify your email first")
                        }
                    }

                } else {
                    onComplete(false, task.exception?.message)
                }
            }
    }

    override fun logout(onComplete: () -> Unit) {
        firebaseAuth.signOut()
        onComplete()

    }

    override fun getCurrentUser() = firebaseAuth.currentUser
}