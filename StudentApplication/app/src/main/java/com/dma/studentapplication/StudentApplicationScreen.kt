package com.dma.studentapplication

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.dma.studentapplication.model.Question
import com.dma.studentapplication.ui.QuestionScreen
import com.dma.studentapplication.ui.SummaryScreen
import com.dma.studentapplication.ui.TopicScreen

enum class StudentAppScreen {
    Topics,
    Questions,
    Summary
}

@Composable
fun StudentApp(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = StudentAppScreen.Topics.name
    ) {

        composable(route = StudentAppScreen.Topics.name) {
            val topics = listOf(
                "Activity & Intent",
                "JetPack Compose",
                "Kotlin",
                "ViewModel & Room"
            )
            TopicScreen(
                topics = topics,
                onCardClick = {navController.navigate(StudentAppScreen.Questions.name)}
            )
        }

        composable(route = StudentAppScreen.Questions.name) {
            val sample = Question(
                questionText = "What is 2 + 2?",
                options = listOf("3", "4", "5", "6"),
                correctAnswerIndex = 1
            )
            QuestionScreen(
                question = sample,
                onCardClick = {navController.navigate(StudentAppScreen.Summary.name)}
                )
        }

        composable(route = StudentAppScreen.Summary.name) {
            SummaryScreen(
                onButtonClick = {navController.navigate(StudentAppScreen.Topics.name)}
            )
        }
    }
}