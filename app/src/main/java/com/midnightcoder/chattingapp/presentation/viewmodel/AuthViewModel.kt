package com.midnightcoder.chattingapp.presentation.viewmodel


import androidx.lifecycle.ViewModel
import com.midnightcoder.chattingapp.domain.repository.AuthRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val repository: AuthRepository
) : ViewModel() {

    private val _authState = MutableStateFlow(AuthState())
    val authState = _authState.asStateFlow()

    init {
        checkAuthStatus()
    }

    fun checkAuthStatus() {
        val user = repository.getCurrentUser()
        _authState.value = _authState.value.copy(
            isAuthenticated = user != null
        )
    }

    fun login(email: String, password: String) {
        _authState.value = _authState.value.copy(isLoading = true)

        repository.login(email, password) { success, error ->
            _authState.value = _authState.value.copy(
                isLoading = false,
                isAuthenticated = success,
                error = error
            )
        }
    }

    fun signup(name: String, email: String, password: String) {
        _authState.value = _authState.value.copy(isLoading = true)

        repository.createAccount(email, password, name) { success, error ->
            _authState.value = _authState.value.copy(
                isLoading = false,
                isAuthenticated = success,
                error = error
            )
        }
    }

    fun logout() {
        repository.logout {
            _authState.value = AuthState()
        }
    }
}

data class AuthState(
    val isLoading: Boolean = false,
    val isAuthenticated: Boolean = false,
    val error: String? = null
)