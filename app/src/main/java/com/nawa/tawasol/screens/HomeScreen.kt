package com.nawa.tawasol.screens

import android.content.res.Configuration
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.components.DayBanner
import com.nawa.tawasol.components.HomeHeader
import com.nawa.tawasol.ui.theme.TawasolTheme
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale


@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
) {
    val arabicLocale = Locale.forLanguageTag("ar")
    val currentDay = remember {
        LocalDate.now()
            .dayOfWeek
            .getDisplayName(TextStyle.FULL, arabicLocale)
    }

    Box(
        modifier = modifier.fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 20.dp),
    ) {
        Column {
            HomeHeader(
                onNotificationClick = {}
            )
            Spacer(modifier = Modifier.height(16.dp))
            DayBanner(
                currentDay = currentDay,

                onDonateClick = {}
            )
        }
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