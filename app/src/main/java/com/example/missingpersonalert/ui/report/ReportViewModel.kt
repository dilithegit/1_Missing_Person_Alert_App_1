package com.example.missingpersonalert.ui.report

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.missingpersonalert.data.model.Report
import com.example.missingpersonalert.data.repository.ReportRepository
import com.example.missingpersonalert.data.repository.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ReportViewModel @Inject constructor(
    private val reportRepository: ReportRepository,
    private val userRepository: UserRepository
) : ViewModel() {
    var name = mutableStateOf("")
    var age = mutableStateOf("")
    var gender = mutableStateOf("Female")
    var location = mutableStateOf("")
    var date = mutableStateOf("")
    var description = mutableStateOf("")
    var clothes = mutableStateOf("")
    var photoUrl = mutableStateOf("")
    
    var isLoading = mutableStateOf(false)
    var isSuccess = mutableStateOf(false)
    var error = mutableStateOf<String?>(null)

    fun submitReport() {
        if (name.value.isEmpty() || age.value.isEmpty() || location.value.isEmpty()) {
            error.value = "Required fields missing"
            return
        }
        isLoading.value = true
        viewModelScope.launch {
            val report = Report(
                missingName = name.value,
                age = age.value.toIntOrNull() ?: 0,
                gender = gender.value,
                lastSeenLocation = location.value,
                lastSeenDate = date.value,
                description = description.value,
                clothesWorn = clothes.value,
                photoUrl = photoUrl.value,
                reporterId = userRepository.getCurrentUserId(),
                reporterPhone = "" // Should fetch from user profile if available
            )
            val result = reportRepository.submitReport(report)
            isLoading.value = false
            if (result.isSuccess) isSuccess.value = true
            else error.value = result.exceptionOrNull()?.message ?: "Failed to submit"
        }
    }
}
