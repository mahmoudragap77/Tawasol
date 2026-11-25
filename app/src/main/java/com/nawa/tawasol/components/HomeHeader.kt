package com.nawa.tawasol.components

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.R
import com.nawa.tawasol.ui.theme.TawasolTheme


@Composable
fun HomeHeader(onNotificationClick: () -> Unit, modifier: Modifier = Modifier) {

    Column(modifier =modifier) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 20.dp, start = 20.dp, end = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Image(
                painter = painterResource(R.drawable.logo),
                contentDescription = stringResource(R.string.charity_logo),
                modifier = Modifier.size(44.dp).clip(CircleShape)

            )
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                SectionDescription(
                    text = stringResource(R.string.greeting_salam),
                    style = MaterialTheme.typography.titleSmall
                )
                SectionDescription(
                    text = stringResource(R.string.charity_name),
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontWeight = FontWeight.Bold
                    ),
                )
            }

            HeaderIcon(
                painter = painterResource(R.drawable.bell),
                description = stringResource(R.string.notification),
                onClick = onNotificationClick,
                modifier = Modifier
                    .clip(CircleShape)
                    .background(MaterialTheme.colorScheme.outlineVariant)

            )
        }
        SectionDescription(
            text = stringResource(R.string.shoha_mansoura_egypt),
            modifier = Modifier.padding(horizontal = 20.dp)
        )
    }
}

@Preview(showSystemUi = true, showBackground = false, locale = "ar")
@Composable
private fun HomeHeaderPreview() {
    TawasolTheme {

        HomeHeader(
            onNotificationClick = {}
        )
    }
}

@Preview(
    showSystemUi = true, showBackground = true, locale = "ar",
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
private fun HomeHeaderNightPreview() {
    TawasolTheme {
        HomeHeader(
            onNotificationClick = {}
        )
    }
}