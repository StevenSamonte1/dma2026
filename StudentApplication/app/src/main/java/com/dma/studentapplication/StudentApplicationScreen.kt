package com.dma.studentapplication

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.dma.studentapplication.data.loadQuestion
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
                "activity_&_intent",
                "jetpack_compose",
                "kotlin",
                "viewModel_&_room"
            )
            TopicScreen(
                topics = topics,
                onCardClick = { topic ->
                    navController.navigate("${StudentAppScreen.Questions.name}/$topic")
                }
            )
        }

        composable(
            route = "${StudentAppScreen.Questions.name}/{topicName}"
        ) { backStackEntry ->

            val topicName = backStackEntry.arguments?.getString("topicName") ?: ""

            val context = LocalContext.current

            val questionList = remember {
                loadQuestion(context = context, topicName = topicName)
            }

            val firstQuestion = questionList.questions[0]

            val sample = Question(
                questionText = "What is 2 + 2?",
                options = listOf("3", "4", "5", "6"),
                correctAnswerIndex = 1
            )
            QuestionScreen(
                question = firstQuestion,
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