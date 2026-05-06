package com.dma.studentapplication.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dma.studentapplication.R
import com.dma.studentapplication.model.Question
import com.dma.studentapplication.model.QuestionResults

@Composable
fun SummaryScreen(
    score: Int,
    total: Int,
    results: List<QuestionResults>,
    onButtonClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        Text(
            text = stringResource(R.string.quiz_finished_header),
            style = MaterialTheme.typography.displayMedium,
            modifier = Modifier
                .padding(16.dp)
        )
        Text(
            text = stringResource(R.string.score_outcome, score, total),
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier
                .padding(8.dp)
        )

        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(results) { result ->
                QuestionResultsCard(result)
            }
        }

        Button(
            onClick = {onButtonClick()},
            contentPadding = PaddingValues(
                horizontal = 8.dp,
                vertical = 4.dp
            ),
            modifier = Modifier
                .padding(16.dp)
                .height(28.dp)

        ) {
            Text(
                text = stringResource(R.string.restart_quiz),
                style = MaterialTheme.typography.bodyLarge,
            )
        }
    }
}

@Composable
fun QuestionResultsCard(
    result: QuestionResults
) {
    val backgroundColor =
        if (result.isCorrect)
            colorResource(R.color.light_green)
        else
            colorResource(R.color.light_red)

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp),

        colors = CardDefaults.cardColors(
            containerColor = backgroundColor
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {

            Text(
                text = result.question.questionText,
                style = MaterialTheme.typography.titleLarge
            )

            Spacer(modifier = Modifier.height(8.dp))
            val answer = result.question.options[result.selectedAnswerIndex]
            if (result.isCorrect) {
                Text(
                    text = stringResource(R.string.correct_answer, answer),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            else {
                Text(
                    text = stringResource(R.string.your_answer, answer),
                    style = MaterialTheme.typography.bodyLarge
                    )
            }
        }
    }
}

@Preview
@Composable
fun SummaryScreenPreview() {
    val score = 5
    val total = 10

    val sample = Question(
        questionText = "What is 2 + 2?",
        options = listOf("3", "4", "5", "6"),
        correctAnswerIndex = 1
    )

    val resultList = listOf(
        QuestionResults(question = sample, selectedAnswerIndex = 1, isCorrect = true),
        QuestionResults(question = sample, selectedAnswerIndex = 2, isCorrect = false),
        QuestionResults(question = sample, selectedAnswerIndex = 1, isCorrect = true),
    )
    SummaryScreen(score = score, total = total, results = resultList, onButtonClick = {})
}

@Preview
@Composable
fun QuestionResultsCardPreview() {
    val sample = Question(
        questionText = "What is 2 + 2?",
        options = listOf("3", "4", "5", "6"),
        correctAnswerIndex = 1
    )

    val resultTrue = QuestionResults(
        question = sample,
        selectedAnswerIndex = 1,
        isCorrect = true
    )

    QuestionResultsCard(result = resultTrue)
}
