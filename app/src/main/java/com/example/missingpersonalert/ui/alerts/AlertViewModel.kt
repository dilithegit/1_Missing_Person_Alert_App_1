package com.example.missingpersonalert.ui.alerts

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.missingpersonalert.data.model.Report
import com.example.missingpersonalert.data.repository.ReportRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AlertViewModel @Inject constructor(
    private val reportRepository: ReportRepository
) : ViewModel() {
    
    val verifiedReports: StateFlow<List<Report>> = reportRepository.getLocalVerifiedReports()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        refresh()
    }

    fun refresh() {
        viewModelScope.launch {
            reportRepository.refreshReports()
        }
    }
}
