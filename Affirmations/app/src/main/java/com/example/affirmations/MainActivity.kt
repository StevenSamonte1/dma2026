package com.example.affirmations

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import com.example.affirmations.data.Datasource
import com.example.affirmations.model.Affirmation
import com.example.affirmations.ui.theme.AffirmationsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AffirmationsTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AffirmationsApp()
                }
            }
        }
    }
}

@Composable
fun AffirmationsApp () {
    val context = LocalContext.current
    var selectedAffirmationId by rememberSaveable() { mutableStateOf<Int?>(null) }
    
    AffirmationList(
        affirmationList = Datasource().loadAffirmations(),
        onCardClick = { affirmation ->
            Toast.makeText(context,affirmation.stringResourceId,Toast.LENGTH_SHORT).show()
            selectedAffirmationId = affirmation.stringResourceId
        }
    )

    val affirmationList = Datasource().loadAffirmations()
    val selectedAffirmation = affirmationList.find { affirmation -> affirmation.stringResourceId == selectedAffirmationId }

    selectedAffirmation?.let { affirmation ->
        AffirmationDialog(
            affirmation = affirmation,
            onDismiss = {selectedAffirmationId = null}
        )
    }
}

@Composable
fun AffirmationList(
    affirmationList: List<Affirmation>,
    onCardClick: (Affirmation) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(modifier = modifier) {
        items(affirmationList) { affirmation ->
            AffirmationsCard(
                affirmation = affirmation,
                onCardClick = {onCardClick(affirmation)},
                modifier = Modifier.padding(8.dp)
            )

        }
    }
}

@Composable
fun AffirmationsCard(
    affirmation: Affirmation,
    onCardClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.clickable {onCardClick()}
    ) {
        Column {
            Image(
                painter = painterResource(affirmation.imageResourceId),
                contentDescription = stringResource(affirmation.stringResourceId),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(194.dp),
                contentScale = ContentScale.Crop
            )
            Text(
                text = stringResource(affirmation.stringResourceId),
                modifier = Modifier.padding(16.dp),
                style = MaterialTheme.typography.headlineSmall
            )
        }
    }
}

@Composable
fun AffirmationDialog(
    affirmation: Affirmation,
    onDismiss: () -> Unit
) {
    Dialog(onDismissRequest = {onDismiss()}) {
        AffirmationsCard(
            affirmation = affirmation,
            onCardClick = {}
        )
    }
}

@Preview(showBackground = true,
    showSystemUi = true,
    name = "My Preview")
@Composable
fun AffirmationsPreview() {
    AffirmationsTheme {
        AffirmationsApp()
    }
}

@Preview
@Composable
fun AffirmationsCardPreview() {
    AffirmationsCard(
        affirmation = Affirmation(R.string.affirmation1, R.drawable.image1),
        onCardClick = {}
    )
}

@Preview
@Composable
fun AffirmationDialogPreview() {
    AffirmationDialog(
        affirmation = Affirmation(R.string.affirmation1, R.drawable.image1),
        onDismiss = {}
    )
}