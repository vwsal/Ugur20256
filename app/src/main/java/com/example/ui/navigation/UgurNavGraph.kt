package com.example.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.ui.UgurViewModel
import com.example.ui.screens.*

@Composable
fun UgurNavGraph(navController: NavHostController, viewModel: UgurViewModel) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(onNavigate = { route -> navController.navigate(route) })
        }
        composable(Screen.Teachers.route) {
            TeachersScreen()
        }
        composable(Screen.Students.route) {
            StudentsScreen()
        }
        composable(Screen.ExamResults.route) {
            ExamResultsScreen(viewModel = viewModel)
        }
        composable(Screen.OnlineExam.route) {
            OnlineExamScreen(viewModel = viewModel, onNavigate = { route -> navController.navigate(route) })
        }
        composable(
            route = Screen.QuizPlay.route,
            arguments = listOf(navArgument("quizId") { type = NavType.StringType })
        ) { backStackEntry ->
            val quizId = backStackEntry.arguments?.getString("quizId") ?: ""
            QuizPlayScreen(quizId = quizId, viewModel = viewModel, onFinish = { navController.popBackStack() })
        }
        composable(Screen.Achievements.route) {
            AchievementsScreen()
        }
        composable(Screen.About.route) {
            AboutScreen()
        }
        composable(Screen.Tracking.route) {
            TrackingScreen()
        }
        composable(Screen.Contact.route) {
            ContactScreen(viewModel = viewModel)
        }
        composable(Screen.Address.route) {
            AddressScreen()
        }
    }
}
