package com.example.missingpersonalert

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.missingpersonalert.ui.MainViewModel
import com.example.missingpersonalert.ui.alerts.AlertFeedScreen
import com.example.missingpersonalert.ui.auth.LoginScreen
import com.example.missingpersonalert.ui.auth.SignupScreen
import com.example.missingpersonalert.ui.emergency.EmergencyScreen
import com.example.missingpersonalert.ui.home.HomeScreen
import com.example.missingpersonalert.ui.police.PoliceVerificationScreen
import com.example.missingpersonalert.ui.report.ReportScreen
import com.example.missingpersonalert.ui.theme.ReUniteTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ReUniteTheme {
                ReUniteApp()
            }
        }
    }
}

@Composable
fun ReUniteApp(viewModel: MainViewModel = hiltViewModel()) {
    val navController = rememberNavController()
    val startDestination = if (viewModel.isLoggedIn()) "home" else "login"

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable("login") { LoginScreen(navController) }
            composable("signup") { SignupScreen(navController) }
            composable("home") { HomeScreen(navController) }
            composable("report") { ReportScreen(navController) }
            composable("alerts") { AlertFeedScreen(navController) }
            composable("police_verification") { PoliceVerificationScreen(navController) }
            composable("emergency") { EmergencyScreen(navController) }
        }
    }
}
