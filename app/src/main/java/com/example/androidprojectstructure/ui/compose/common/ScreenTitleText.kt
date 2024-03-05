package com.example.androidprojectstructure.ui.compose.common

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp

@Composable
fun ScreenTitleText(
    modifier: Modifier = Modifier,
    titleText: String = "",
    titleTextAlign: TextAlign = TextAlign.Center
) {
    Text(
        modifier = modifier.fillMaxWidth(),
        text = titleText,
        textAlign = titleTextAlign,
        fontSize = 26.sp,
        color = Color.Black,
        fontWeight = FontWeight.Medium
    )
}

@Preview
@Composable
private fun Preview() {
    Surface {
        ScreenTitleText(titleText = "App Project Structure")
    }
}