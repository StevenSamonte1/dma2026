package com.dma.studentapplication.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.dma.studentapplication.R

val AdlamDisplay = FontFamily(
    Font(R.font.adlamdisplay_regular)
)

val ArOneSans = FontFamily(
    Font(R.font.aronesans_regular),
    Font(R.font.aronesans_bold, FontWeight.Bold)
)

// Set of Material typography styles to start with
val Typography = Typography(
    titleLarge = TextStyle(
        fontFamily = AdlamDisplay,
        fontWeight = FontWeight.Normal,
        fontSize = 22.sp
    ),

    displayLarge = TextStyle(
        fontFamily = AdlamDisplay,
        fontWeight = FontWeight.Normal,
        fontSize = 36.sp
    ),

    displayMedium = TextStyle(
        fontFamily = ArOneSans,
        fontWeight = FontWeight.Bold,
        fontSize = 24.sp
    ),

    bodyLarge = TextStyle(
        fontFamily = ArOneSans,
        fontWeight = FontWeight.Normal,
        fontSize = 18.sp
    ),

    labelSmall = TextStyle(
        fontFamily = ArOneSans,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp
    )
)