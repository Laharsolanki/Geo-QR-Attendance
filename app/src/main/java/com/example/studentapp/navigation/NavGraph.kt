package com.example.studentapp.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.studentapp.ui.screens.attendance.AttendanceHistoryScreen
import com.example.studentapp.ui.screens.dashboard.DashboardScreen
import com.example.studentapp.ui.screens.login.LoginScreen
import com.example.studentapp.ui.screens.myattendance.MyAttendanceScreen
import com.example.studentapp.ui.screens.profile.ProfileScreen
import com.example.studentapp.ui.screens.qrscanner.QRScannerScreen

sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Dashboard : Screen("dashboard/{studentId}") {
        fun createRoute(studentId: String) = "dashboard/$studentId"
    }
    object QRScanner : Screen("qr_scanner/{studentId}") {
        fun createRoute(studentId: String) = "qr_scanner/$studentId"
    }
    object AttendanceHistory : Screen("attendance_history/{studentId}") {
        fun createRoute(studentId: String) = "attendance_history/$studentId"
    }
    object MyAttendance : Screen("my_attendance/{studentId}") {
        fun createRoute(studentId: String) = "my_attendance/$studentId"
    }
    object Profile : Screen("profile/{studentId}") {
        fun createRoute(studentId: String) = "profile/$studentId"
    }
}

@Composable
fun NavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    startDestination: String = Screen.Login.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(Screen.Login.route) {
            LoginScreen(
                onLoginSuccess = { studentId ->
                    navController.navigate(Screen.Dashboard.createRoute(studentId)) {
                        popUpTo(Screen.Login.route) { inclusive = true }
                    }
                }
            )
        }
        
        composable(Screen.Dashboard.route) { backStackEntry ->
            val studentId = backStackEntry.arguments?.getString("studentId") ?: ""
            DashboardScreen(
                studentId = studentId,
                onNavigateToQRScanner = { navController.navigate(Screen.QRScanner.createRoute(studentId)) },
                onNavigateToHistory = { navController.navigate(Screen.AttendanceHistory.createRoute(studentId)) },
                onNavigateToMyAttendance = { navController.navigate(Screen.MyAttendance.createRoute(studentId)) },
                onLogout = { navController.navigate(Screen.Login.route) { popUpTo(0) { inclusive = true } } }
            )
        }
        
        composable(Screen.QRScanner.route) { backStackEntry ->
            val studentId = backStackEntry.arguments?.getString("studentId") ?: ""
            QRScannerScreen(
                studentId = studentId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.AttendanceHistory.route) { backStackEntry ->
            val studentId = backStackEntry.arguments?.getString("studentId") ?: ""
            AttendanceHistoryScreen(
                studentId = studentId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.MyAttendance.route) { backStackEntry ->
            val studentId = backStackEntry.arguments?.getString("studentId") ?: ""
            MyAttendanceScreen(
                studentId = studentId,
                onNavigateBack = { navController.popBackStack() }
            )
        }
        
        composable(Screen.Profile.route) { backStackEntry ->
            val studentId = backStackEntry.arguments?.getString("studentId") ?: ""
            ProfileScreen(
                studentId = studentId,
                onNavigateBack = { navController.popBackStack() },
                onLogout = { navController.navigate(Screen.Login.route) { popUpTo(0) { inclusive = true } } }
            )
        }
    }
}
