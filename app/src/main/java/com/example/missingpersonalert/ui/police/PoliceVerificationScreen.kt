package com.example.missingpersonalert.ui.police

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.missingpersonalert.data.model.Report

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PoliceVerificationScreen(
    navController: NavController,
    viewModel: PoliceViewModel = hiltViewModel()
) {
    val reports by viewModel.pendingReports.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Police Verification") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        if (reports.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text("No pending reports.")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(reports) { report ->
                    PoliceReportCard(
                        report = report,
                        onVerify = { viewModel.verify(report.id) },
                        onReject = { viewModel.reject(report.id) }
                    )
                }
            }
        }
    }
}

@Composable
fun PoliceReportCard(report: Report, onVerify: () -> Unit, onReject: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(report.missingName, style = MaterialTheme.typography.titleLarge)
            Text("Age: ${report.age} | Location: ${report.lastSeenLocation}")
            Spacer(modifier = Modifier.height(8.dp))
            Text(report.description)
            
            Row(modifier = Modifier.fillMaxWidth().padding(top = 16.dp), horizontalArrangement = Arrangement.End) {
                TextButton(onClick = onReject, colors = ButtonDefaults.textButtonColors(contentColor = MaterialTheme.colorScheme.error)) {
                    Text("Reject")
                }
                Spacer(modifier = Modifier.width(8.dp))
                Button(onClick = onVerify) {
                    Text("Verify Case")
                }
            }
        }
    }
}
