package com.app.uistatemanagementdemo.ui

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.androidprojectstructure.ui.theme.primaryGreen

@Composable
fun ExampleButtonComponent(
    modifier: Modifier = Modifier,
    text: String,
    isLoading: Boolean = false,
    onClick: () -> Unit,
) {

    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = primaryGreen
        ),
        modifier = modifier
            .heightIn(48.dp)
            .fillMaxWidth(),

        ) {

        if (isLoading) {
            CircularLoader(
                modifier = Modifier.size(18.dp),
                color = White
            )
        } else {
            Text(text = text, fontSize = 18.sp)
        }
    }
}