package com.dma.studentapplication

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.dma.studentapplication.data.loadQuestion
import com.dma.studentapplication.model.Question
import com.dma.studentapplication.model.Topics
import com.dma.studentapplication.ui.QuestionScreen
import com.dma.studentapplication.ui.QuizViewModel
import com.dma.studentapplication.ui.SummaryScreen
import com.dma.studentapplication.ui.TopicScreen

enum class StudentAppScreen {
    Topics,
    Questions,
    Summary
}

@Composable
fun StudentApp(
    viewModel: QuizViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    val uiState by viewModel.uiState.collectAsState()
    NavHost(
        navController = navController,
        startDestination = StudentAppScreen.Topics.name
    ) {

        composable(route = StudentAppScreen.Topics.name) {
            val topics = listOf(
                Topics(
                    titleId = R.string.activity_and_intent_title,
                    filename = "activity_&_intent"
                ),
                Topics(
                    titleId = R.string.jetpack_compose_title,
                    filename = "jetpack_compose"
                ),
                Topics(
                    titleId = R.string.kotlin_title,
                    filename = "kotlin"
                ),
            )
            TopicScreen(
                topics = topics,
                onCardClick = { topic ->
                    viewModel.setTopicFilename(topic.filename)
                    navController.navigate(StudentAppScreen.Questions.name)
                }
            )
        }

        composable(route = StudentAppScreen.Questions.name) {
            val filename = uiState.selectedTopicFilename

            val context = LocalContext.current

            val questionList = remember {
                loadQuestion(context = context, topicName = filename)
            }

            var currentQuestionIndex by rememberSaveable { mutableStateOf(0) }
            val currentQuestion = questionList.questions[currentQuestionIndex]

            var correctAnswerCount by rememberSaveable { mutableStateOf(0) }

            QuestionScreen(
                question = currentQuestion,
                onCardClick = { answerIndex ->
                    if (answerIndex == currentQuestion.correctAnswerIndex) {
                        correctAnswerCount++
                    }
                    if (currentQuestionIndex < questionList.questions.lastIndex) {
                        currentQuestionIndex++
                    }
                    else
                    {
                        navController.navigate(
                            "${StudentAppScreen.Summary.name}/$correctAnswerCount"
                        )
                    }
                }
            )
        }

        composable(
            route = "${StudentAppScreen.Summary.name}/{score}"
        ) { backStackEntry ->

            val score = backStackEntry.arguments?.getString("score")?.toIntOrNull() ?: 0

            val total = 24

            SummaryScreen(
                score = score,
                total = total,
                onButtonClick = {navController.navigate(StudentAppScreen.Topics.name)}
            )
        }
    }
}