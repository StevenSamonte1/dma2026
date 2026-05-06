package com.dma.studentapplication.model

data class QuestionResults(
    val question: Question,
    val selectedAnswerIndex: Int,
    val isCorrect: Boolean
)
