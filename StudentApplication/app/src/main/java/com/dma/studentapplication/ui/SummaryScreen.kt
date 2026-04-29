package com.dma.studentapplication.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun SummaryScreen() {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxHeight()
    ) {
        Text(
            text = "Quiz Finished!",
            modifier = Modifier
                .padding(16.dp)
        )
        Text(
            text = "You Scored 10 out of 10",
            modifier = Modifier
                .padding(8.dp)
        )
    }
}

@Preview
@Composable
fun SummaryScreenPreview() {
    SummaryScreen()
}