package com.example.ui.navigation

sealed class Screen(val route: String, val title: String, val iconName: String) {
    object Home : Screen("home", "Ana Səhifə", "home")
    object Teachers : Screen("teachers", "Müəllimlər", "school")
    object Students : Screen("students", "Şagirdlər", "people")
    object ExamResults : Screen("exam_results", "Sınaq Nəticələri", "search")
    object OnlineExam : Screen("online_exam", "Online Sınaq", "quiz")
    object QuizPlay : Screen("quiz_play/{quizId}", "İmtahan", "quiz") {
        fun createRoute(quizId: String) = "quiz_play/$quizId"
    }
    object Achievements : Screen("achievements", "Uğurlarımız", "emoji_events")
    object About : Screen("about", "Haqqında", "info")
    object Tracking : Screen("tracking", "Onlayn İzləmə", "visibility")
    object Contact : Screen("contact", "Əlaqə", "phone")
    object Address : Screen("address", "Ünvanlar", "location_on")
}
