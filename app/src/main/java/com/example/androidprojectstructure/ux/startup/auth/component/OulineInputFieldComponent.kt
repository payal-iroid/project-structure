package com.example.androidprojectstructure.ux.startup.auth.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color.Companion.Transparent
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.androidprojectstructure.ui.theme.Black20
import com.example.androidprojectstructure.ui.theme.Black3A
import com.example.androidprojectstructure.ui.theme.GreyA5
import com.example.androidprojectstructure.ui.theme.primaryGreen
import com.example.androidprojectstructure.ui.theme.primaryGreen30


@Composable
fun OutlineTextFieldComponent(
    value: String,
    onValueChange: (String) -> Unit,
    header: String,
    modifier: Modifier = Modifier,
    isEnable: Boolean = true,
    errorMessage: String? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    @DrawableRes leadingIcon: Int? = null,
) {

    val isError = !errorMessage.isNullOrBlank()
    val tint = if (isError) MaterialTheme.colorScheme.error else null

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {

        Text(
            text = header,
            fontWeight = FontWeight.Medium,
            color = Black3A,
            fontSize = 14.sp,
            modifier = Modifier.padding(start = 18.dp)
        )


        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            shape = RoundedCornerShape(50),
            enabled = isEnable,
            placeholder = {
                Text(
                    text = header,
                    fontWeight = FontWeight.Normal,
                    fontSize = 14.sp,
                    color = GreyA5
                )
            },
            singleLine = true,
            colors = TextFieldDefaults.colors(
                focusedIndicatorColor = Black20,
                unfocusedIndicatorColor = Black20,
                focusedContainerColor = White,
                unfocusedContainerColor = White,
                disabledIndicatorColor = Black20,
                disabledContainerColor = Transparent,
                disabledTextColor = Black20,
                cursorColor = primaryGreen,
                selectionColors = TextSelectionColors(handleColor = primaryGreen, backgroundColor = primaryGreen30),
                errorContainerColor = White,
            ),
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            isError = isError,
            modifier = Modifier
                .fillMaxWidth()
        )

        if (isError && !errorMessage.isNullOrBlank()) {
            Text(
                text = errorMessage,
                color = MaterialTheme.colorScheme.error,
                fontWeight = FontWeight.Normal,
                fontSize = 12.sp,
                lineHeight = 16.sp,
                modifier = Modifier
                    .padding(start = 16.dp)
                    .offset(y = (-4).dp),
            )
        }
    }
}


@Preview(showBackground = true)
@Composable
private fun TextField() {
    OutlineTextFieldComponent(
        value = "name",
        isEnable = false,
        onValueChange = {},
        header = "First Name",
        keyboardOptions = KeyboardOptions.Default.copy(
            imeAction = ImeAction.Next
        )
    )
}