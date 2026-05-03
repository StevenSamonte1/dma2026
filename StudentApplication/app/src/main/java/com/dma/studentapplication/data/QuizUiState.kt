package com.dma.studentapplication.data

import com.dma.studentapplication.model.Question

data class QuizUiState(
    val questions: List<Question> = emptyList(),

    val selectedTopicFilename: String = "",

    val currentQuestionIndex: Int = 0,

    val score: Int = 0,

    val isQuizFinished: Boolean = false
)
