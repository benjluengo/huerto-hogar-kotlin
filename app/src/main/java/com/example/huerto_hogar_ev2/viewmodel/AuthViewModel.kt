package com.example.huerto_hogar_ev2.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel : ViewModel() {
    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn

    private val _loginError = MutableStateFlow<String?>(null)
    val loginError: StateFlow<String?> = _loginError

    fun login(email: String, password: String) {
        viewModelScope.launch {
            // Simular autenticación
            if (email.isNotEmpty() && password.isNotEmpty()) {
                _isLoggedIn.value = true
                _loginError.value = null
            } else {
                _loginError.value = "Credenciales inválidas"
            }
        }
    }

    fun logout() {
        _isLoggedIn.value = false
    }
}
