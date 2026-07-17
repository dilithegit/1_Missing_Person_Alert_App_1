package com.example.missingpersonalert.ui.report

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReportScreen(
    navController: NavController,
    viewModel: ReportViewModel = hiltViewModel()
) {
    if (viewModel.isSuccess.value) {
        AlertDialog(
            onDismissRequest = { navController.popBackStack() },
            confirmButton = { TextButton(onClick = { navController.popBackStack() }) { Text("OK") } },
            title = { Text("Success") },
            text = { Text("Report submitted successfully and is pending verification.") }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Report Missing Person") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedTextField(value = viewModel.name.value, onValueChange = { viewModel.name.value = it }, label = { Text("Missing Person's Full Name") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = viewModel.age.value, onValueChange = { viewModel.age.value = it }, label = { Text("Age") }, modifier = Modifier.fillMaxWidth())
            
            Text("Gender")
            Row {
                listOf("Female", "Male", "Other").forEach { g ->
                    Row(modifier = Modifier.padding(end = 8.dp)) {
                        RadioButton(selected = viewModel.gender.value == g, onClick = { viewModel.gender.value = g })
                        Text(g)
                    }
                }
            }

            OutlinedTextField(value = viewModel.location.value, onValueChange = { viewModel.location.value = it }, label = { Text("Last Seen Location") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = viewModel.date.value, onValueChange = { viewModel.date.value = it }, label = { Text("Last Seen Date") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = viewModel.description.value, onValueChange = { viewModel.description.value = it }, label = { Text("Description") }, modifier = Modifier.fillMaxWidth(), minLines = 3)
            OutlinedTextField(value = viewModel.clothes.value, onValueChange = { viewModel.clothes.value = it }, label = { Text("Clothes Worn") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(value = viewModel.photoUrl.value, onValueChange = { viewModel.photoUrl.value = it }, label = { Text("Photo URL") }, modifier = Modifier.fillMaxWidth())

            viewModel.error.value?.let { Text(it, color = MaterialTheme.colorScheme.error) }

            if (viewModel.isLoading.value) {
                CircularProgressIndicator(modifier = Modifier.padding(top = 16.dp))
            } else {
                Button(
                    onClick = { viewModel.submitReport() },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 16.dp)
                ) {
                    Text("Submit Report")
                }
            }
        }
    }
}
