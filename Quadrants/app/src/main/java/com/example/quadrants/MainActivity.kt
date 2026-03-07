package com.example.quadrants

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.quadrants.ui.theme.QuadrantsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            QuadrantsTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    MainPage()
                }
            }
        }
    }
}

@Composable
fun MainPage() {
    Column(Modifier.fillMaxSize()
    ) {
        Row(Modifier.weight(1f)
        ) {
            Quadrants(
                title = stringResource(R.string.France),
                message = stringResource(R.string.empty_string),
                backgroundColor = colorResource(R.color.quadrant_1_bg),
                flag = painterResource(R.drawable.france),
                modifier = Modifier.weight(1f)
            )
            Quadrants(
                title = stringResource(R.string.Australia),
                message = stringResource(R.string.empty_string),
                backgroundColor = colorResource(R.color.quadrant_2_bg),
                flag = painterResource(R.drawable.australia),
                modifier = Modifier.weight(1f)
            )
        }
        Row(Modifier.weight(1f)
        ) {
            Quadrants(
                title = stringResource(R.string.Philippines),
                message = stringResource(R.string.empty_string),
                backgroundColor = colorResource(R.color.quadrant_3_bg),
                flag = painterResource(R.drawable.philippines),
                modifier = Modifier.weight(1f)
            )
            Quadrants(
                title = stringResource(R.string.Tanzania),
                message = stringResource(R.string.empty_string),
                backgroundColor = colorResource(R.color.quadrant_4_bg),
                flag = painterResource(R.drawable.tanzania),
                modifier = Modifier.weight(1f)
            )
        }

    }
}

@Composable
fun Quadrants(
    title: String = "Title",
    message: String = "Message",
    backgroundColor: Color = Color.Gray,
    flag: Painter? = painterResource(R.drawable.default_flag),
    modifier: Modifier = Modifier
) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .background(backgroundColor)
            .padding(16.dp)
            .fillMaxSize()

    ) {
        if (flag != null) {
            Image(
                painter = flag,
                contentDescription = null,
                modifier = Modifier
                    .size(width = 200.dp, height = 80.dp)
                    .padding(bottom = 10.dp)
            )
        }
        Text(
            text = title,
            fontWeight = FontWeight.Bold,
            modifier = Modifier
                .padding(bottom = 16.dp)

        )
        Text(
            text = message,
            textAlign = TextAlign.Justify

        )
    }
}

@Preview(showBackground = true)
@Composable
fun QuadrantsPreview() {
    QuadrantsTheme {
        Quadrants()
    }
}

@Preview(showBackground = true)
@Composable
fun MainPagePreview() {
    QuadrantsTheme {
        MainPage()
    }
}