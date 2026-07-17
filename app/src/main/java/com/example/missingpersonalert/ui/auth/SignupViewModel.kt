package com.example.missingpersonalert.ui.auth

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.missingpersonalert.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignupViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {
    var fullName = mutableStateOf("")
    var phone = mutableStateOf("")
    var email = mutableStateOf("")
    var password = mutableStateOf("")
    var userType = mutableStateOf("Community")
    var isLoading = mutableStateOf(false)
    var error = mutableStateOf<String?>(null)

    fun signup(onSuccess: () -> Unit) {
        if (fullName.value.isEmpty() || email.value.isEmpty() || password.value.isEmpty()) {
            error.value = "Fill in required fields"
            return
        }
        isLoading.value = true
        viewModelScope.launch {
            val result = userRepository.signup(fullName.value, phone.value, email.value, password.value, userType.value)
            isLoading.value = false
            if (result.isSuccess) onSuccess()
            else error.value = result.exceptionOrNull()?.message ?: "Signup failed"
        }
    }
}
