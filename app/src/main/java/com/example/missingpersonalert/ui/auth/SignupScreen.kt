package com.example.missingpersonalert.ui.auth

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController

@Composable
fun SignupScreen(
    navController: NavController,
    viewModel: SignupViewModel = hiltViewModel()
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Create Account", fontSize = 28.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(24.dp))

        OutlinedTextField(value = viewModel.fullName.value, onValueChange = { viewModel.fullName.value = it }, label = { Text("Full Name") }, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(value = viewModel.phone.value, onValueChange = { viewModel.phone.value = it }, label = { Text("Phone") }, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(value = viewModel.email.value, onValueChange = { viewModel.email.value = it }, label = { Text("Email") }, modifier = Modifier.fillMaxWidth())
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(value = viewModel.password.value, onValueChange = { viewModel.password.value = it }, label = { Text("Password") }, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth())
        
        Spacer(modifier = Modifier.height(16.dp))
        Text("User Type", style = MaterialTheme.typography.labelLarge)
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(selected = viewModel.userType.value == "Community", onClick = { viewModel.userType.value = "Community" })
            Text("Community")
            Spacer(modifier = Modifier.width(16.dp))
            RadioButton(selected = viewModel.userType.value == "Police", onClick = { viewModel.userType.value = "Police" })
            Text("Police")
        }

        viewModel.error.value?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        Spacer(modifier = Modifier.height(24.dp))

        if (viewModel.isLoading.value) {
            CircularProgressIndicator()
        } else {
            Button(onClick = { viewModel.signup { navController.navigate("home") { popUpTo("login") { inclusive = true } } } }, modifier = Modifier.fillMaxWidth()) {
                Text("Signup")
            }
            TextButton(onClick = { navController.popBackStack() }) {
                Text("Back to Login", color = MaterialTheme.colorScheme.secondary)
            }
        }
    }
}
