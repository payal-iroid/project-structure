package com.example.androidprojectstructure.ux.component

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color.Companion.White
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight.Companion.W600
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.sp
import com.example.androidprojectstructure.R
import com.example.androidprojectstructure.utils.alias.drawable

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavigateUpTopBarComponent(
    modifier: Modifier = Modifier,
    title: String,
    @DrawableRes upIcon: Int = drawable.ic_left_arrow,
    isUpVisible: Boolean = true,
    navigateUp: () -> Unit = {},
) {

    CenterAlignedTopAppBar(
        title = {
            Text(
                text = title,
                fontSize = 22.sp,
                fontFamily = FontFamily.Monospace,
                fontWeight = W600,
            )
        },
        navigationIcon = {

            if (isUpVisible)
                IconButton(onClick = navigateUp) {
                    Image(
                        painter = painterResource(id = upIcon),
                        contentDescription = stringResource(R.string.navigate_back)
                    )
                }
        },
        modifier = modifier,
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = White
        )
    )

}


@Preview(showBackground = true)
@Composable
private fun NavigationUpPreview() {
    NavigateUpTopBarComponent(title = "Create Match") {

    }

}