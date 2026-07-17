package com.example.missingpersonalert.ui.police

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.missingpersonalert.data.model.Report
import com.example.missingpersonalert.data.repository.ReportRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PoliceViewModel @Inject constructor(
    private val reportRepository: ReportRepository
) : ViewModel() {

    val pendingReports: StateFlow<List<Report>> = reportRepository.getLocalReports()
        .map { list -> list.filter { it.status == "pending_verification" } }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun verify(reportId: String) {
        viewModelScope.launch {
            reportRepository.verifyReport(reportId, "verified")
        }
    }

    fun reject(reportId: String) {
        viewModelScope.launch {
            reportRepository.verifyReport(reportId, "rejected")
        }
    }
}
