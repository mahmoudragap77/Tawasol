package com.nawa.tawasol.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.R
import com.nawa.tawasol.ui.theme.TawasolTheme


@Composable
fun HomeHeader(onNotificationClick :() -> Unit ,modifier: Modifier = Modifier) {

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(20.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        HeaderIcon(
            painter = painterResource(R.drawable.bell),
            description = stringResource(R.string.back),
            onClick = onNotificationClick,
            modifier = Modifier.background(MaterialTheme.colorScheme.surface)

        )
        Column(
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            SectionDescription(
                text = "السلام عليكم",
                style = MaterialTheme.typography.titleSmall
            )
            SectionDescription(
                text = "جمعية تواصل الخيرية",
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.Bold
                ),
            )
        }

        HeaderIcon(
            painter = painterResource(R.drawable.bowl),
            description = stringResource(R.string.back),
            onClick = {},
            modifier = Modifier.background(MaterialTheme.colorScheme.surface)
        )
    }
}

@Preview(showSystemUi = true, showBackground = false)
@Composable
private fun HomeHeaderPreview() {
    TawasolTheme {

        HomeHeader(
            onNotificationClick = {}
        )
    }
}