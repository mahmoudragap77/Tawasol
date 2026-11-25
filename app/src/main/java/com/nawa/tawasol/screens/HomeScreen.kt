package com.nawa.tawasol.screens

import android.content.res.Configuration
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.nawa.tawasol.components.HomeHeader
import com.nawa.tawasol.ui.theme.TawasolTheme


@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
) {

    Box(
        modifier = modifier.fillMaxSize(),
    ) {
        HomeHeader(
            onNotificationClick = {}
        )
    }

}

@Preview(showSystemUi = true, locale = "ar")
@Composable
private fun HomeScreenPreview() {
    TawasolTheme {
        HomeScreen()
    }

}

@Preview(
    showSystemUi = true, locale = "ar",
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL,
    showBackground = true
)
@Composable
private fun HomeScreenNightPreview() {
    TawasolTheme {
        HomeScreen()
    }

}