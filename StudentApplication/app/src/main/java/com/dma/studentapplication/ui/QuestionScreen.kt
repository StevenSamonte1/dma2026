package com.dma.studentapplication.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.dma.studentapplication.R
import com.dma.studentapplication.model.Question

@Composable
fun QuestionScreen(
    question: Question,
    questionNo: Int,
    onCardClick: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxHeight()
            .statusBarsPadding()
            .padding(16.dp)
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp)
        ) {
            Text(
                text = stringResource(R.string.question_num, questionNo),
                style = MaterialTheme.typography.labelSmall,
                modifier = Modifier.padding(8.dp),
            )
            Text(
                text = question.questionText,
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(8.dp),
            )

            question.options.forEachIndexed { index, option ->
                val optionLetter = 'A' + index
                AnswerCard(
                    answerText = "$optionLetter. $option",
                    onClick = {onCardClick(index)}
                )
            }
        }

    }
}

@Composable
fun AnswerCard(
    answerText: String,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable {onClick()}
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
        ) {
            Text(
                text = answerText,
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Preview
@Composable
fun QuestionScreenPreview() {
    val sample = Question(
        questionText = "What is 2 + 2?",
        options = listOf("3", "4", "5", "6"),
        correctAnswerIndex = 1
    )
    val questionNum = 1
    QuestionScreen(
        question = sample,
        questionNo = questionNum,
        onCardClick = {}
    )
}
