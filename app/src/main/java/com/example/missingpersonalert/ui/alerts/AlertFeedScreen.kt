package com.example.missingpersonalert.ui.alerts

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.missingpersonalert.data.model.Report

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AlertFeedScreen(
    navController: NavController,
    viewModel: AlertViewModel = hiltViewModel()
) {
    val reports by viewModel.verifiedReports.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Live Alerts") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.refresh() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Refresh")
                    }
                }
            )
        }
    ) { padding ->
        if (reports.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = androidx.compose.ui.Alignment.Center) {
                Text("No verified alerts yet.")
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize().padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(reports) { report ->
                    ReportCard(report)
                }
            }
        }
    }
}

@Composable
fun ReportCard(report: Report) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(report.missingName, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text("Status: ${report.status}", color = MaterialTheme.colorScheme.secondary, style = MaterialTheme.typography.labelLarge)
            Spacer(modifier = Modifier.height(8.dp))
            Text("Age: ${report.age} | ${report.gender}")
            Text("Last seen: ${report.lastSeenLocation}")
            Text("Date: ${report.lastSeenDate}")
            
            if (!report.description.isNullOrEmpty()) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(report.description, style = MaterialTheme.typography.bodyMedium, color = Color.Gray)
            }
            
            Button(
                onClick = { /* Open details or maps */ },
                modifier = Modifier.align(androidx.compose.ui.Alignment.End).padding(top = 8.dp)
            ) {
                Text("Details")
            }
        }
    }
}
