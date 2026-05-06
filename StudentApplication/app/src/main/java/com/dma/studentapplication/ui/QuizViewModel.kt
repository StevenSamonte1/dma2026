package com.dma.studentapplication.ui


import android.content.Context
import androidx.lifecycle.ViewModel
import com.dma.studentapplication.data.QuizUiState
import com.dma.studentapplication.data.loadQuestion
import com.dma.studentapplication.model.QuestionResults
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class QuizViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(QuizUiState())
    val uiState: StateFlow<QuizUiState> = _uiState.asStateFlow()

    fun setTopicFilename(filename: String) {

        _uiState.update { currentState ->
            currentState.copy(selectedTopicFilename = filename)
        }
    }

    fun loadQuiz(
        context: Context,
        topicName: String
    ) {
        val questionList = loadQuestion(context = context, topicName = topicName)

        _uiState.value = QuizUiState(questions = questionList.questions)
    }

    fun submitAnswer(answerIndex: Int) {

        val currentState = _uiState.value

        val currentQuestion = currentState.questions[currentState.currentQuestionIndex]

        var newScore = currentState.score

        val isCorrect = answerIndex == currentQuestion.correctAnswerIndex

        if (isCorrect) {
            newScore++
        }

        val result = QuestionResults(
            question = currentQuestion,
            selectedAnswerIndex = answerIndex,
            isCorrect = isCorrect
        )
        val updatedResults = currentState.results + result

        val isLastQuestion = currentState.currentQuestionIndex == currentState.questions.lastIndex

        if (isLastQuestion) {

            _uiState.value = currentState.copy(
                score = newScore,
                results = updatedResults,
                isQuizFinished = true
            )

        } else {

            _uiState.value = currentState.copy(
                currentQuestionIndex = currentState.currentQuestionIndex + 1,
                score = newScore,
                results = updatedResults
            )
        }
    }
}