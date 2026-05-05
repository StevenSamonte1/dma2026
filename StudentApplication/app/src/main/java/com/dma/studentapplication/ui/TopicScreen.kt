package com.dma.studentapplication.ui

import android.adservices.topics.Topic
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBars
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.dma.studentapplication.R
import com.dma.studentapplication.model.Topics
import java.time.format.TextStyle

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopicScreen(
    topics: List<Topics>,
    onCardClick: (Topics) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier
            .fillMaxHeight()
            .statusBarsPadding()
            .padding(16.dp)

    ) {
        Text(
            text = stringResource(R.string.android_topics_header),
            style = MaterialTheme.typography.displayMedium,
        )

        Spacer(modifier = Modifier.height(16.dp))

        topics.forEach { topic ->
            TopicCard(
                topic = topic,
                onClick = { onCardClick(topic) }
            )
        }
    }
}


@Composable
fun TopicCard(
    topic: Topics,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable {onClick()}
    ) {
        Text(
            text = stringResource(topic.titleId),
            style = MaterialTheme.typography.bodyLarge,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview
@Composable
fun TopicScreenPreview() {
    val topics = listOf(
        Topics(
            titleId = R.string.activity_and_intent_title,
            filename = "activity_&amp;_intent"
        ),
        Topics(
            titleId = R.string.jetpack_compose_title,
            filename = "jetpack_compose"
        ),
        Topics(
            titleId = R.string.kotlin_title,
            filename = "kotlin"
        )
    )
    TopicScreen(topics = topics, onCardClick = {})
}
