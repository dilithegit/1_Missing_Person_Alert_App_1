package com.example.missingpersonalert.ui.home

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.missingpersonalert.data.repository.UserRepository

@Composable
fun HomeScreen(
    navController: NavController,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val userRepository = viewModel.userRepository
    val userType = userRepository.getUserType()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Home Dashboard", style = MaterialTheme.typography.headlineMedium)
        Text("Logged in as: $userType", style = MaterialTheme.typography.bodyMedium)
        
        Spacer(modifier = Modifier.height(16.dp))

        MenuButton("Report Missing", Icons.Default.Add) { navController.navigate("report") }
        MenuButton("Live Map & Alerts", Icons.Default.Notifications) { navController.navigate("alerts") }
        MenuButton("My Reports", Icons.Default.List) { /* navController.navigate("my_reports") */ }
        
        if (userType == "Police" || userType == "Admin") {
            MenuButton("Police Verification", Icons.Default.CheckCircle) { navController.navigate("police_verification") }
        }
        
        MenuButton("Emergency Contacts", Icons.Default.Phone) { navController.navigate("emergency") }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = { 
                userRepository.logout()
                navController.navigate("login") { popUpTo(0) }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.secondary)
        ) {
            Text("Log out")
        }
    }
}

@Composable
fun MenuButton(title: String, icon: ImageVector, onClick: () -> Unit) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(56.dp),
        shape = MaterialTheme.shapes.medium
    ) {
        Icon(icon, contentDescription = null)
        Spacer(modifier = Modifier.width(12.dp))
        Text(title, style = MaterialTheme.typography.titleMedium)
    }
}
