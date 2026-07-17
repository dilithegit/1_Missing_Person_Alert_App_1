package com.example.missingpersonalert.ui.auth

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.missingpersonalert.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {
    var email = mutableStateOf("")
    var password = mutableStateOf("")
    var isLoading = mutableStateOf(false)
    var error = mutableStateOf<String?>(null)

    fun login(onSuccess: () -> Unit) {
        if (email.value.isEmpty() || password.value.isEmpty()) {
            error.value = "Please fill in all fields"
            return
        }
        isLoading.value = true
        error.value = null
        viewModelScope.launch {
            val result = userRepository.login(email.value, password.value)
            isLoading.value = false
            if (result.isSuccess) {
                onSuccess()
            } else {
                error.value = result.exceptionOrNull()?.message ?: "Login failed"
            }
        }
    }
}
