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
                Topics(
                    titleId = R.string.viewmodel_and_room_title,
                    filename = "viewmodel_&_room"
                )
            )

            val context = LocalContext.current

            TopicScreen(
                topics = topics,
                onCardClick = { topic ->
                    viewModel.loadQuiz(context = context, topicName = topic.filename)
                    navController.navigate(StudentAppScreen.Questions.name)
                }
            )
        }

        composable(route = StudentAppScreen.Questions.name) {

            val currentQuestion = uiState.questions.getOrNull(uiState.currentQuestionIndex)
            val questionIdx = uiState.currentQuestionIndex + 1
            if (currentQuestion != null) {
                QuestionScreen(
                    question = currentQuestion,
                    questionNo = questionIdx,
                    onCardClick = { answerIndex ->
                        viewModel.submitAnswer(answerIndex)
                        if (uiState.isQuizFinished) {
                            navController.navigate(StudentAppScreen.Summary.name)
                        }
                    }
                )
            }
        }

        composable(route = StudentAppScreen.Summary.name) {

            val score = uiState.score
            val total = uiState.questions.size
            val results = uiState.results

            SummaryScreen(
                score = score,
                total = total,
                results = results,
                onButtonClick = {navController.navigate(StudentAppScreen.Topics.name)}
            )
        }
    }
}