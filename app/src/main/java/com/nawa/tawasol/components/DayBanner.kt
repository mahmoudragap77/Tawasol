package com.nawa.tawasol.components

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nawa.tawasol.R
import com.nawa.tawasol.ui.theme.TawasolTheme

@Composable
fun DayBanner(currentDay: String, onDonateClick: () -> Unit, modifier: Modifier = Modifier) {

    val interaction = remember { MutableInteractionSource() }
    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.primaryContainer)
            .padding(20.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            SectionDescription(
                text = stringResource(R.string.today_is, currentDay),
                style = MaterialTheme.typography.labelLarge.copy(
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontWeight = FontWeight.ExtraBold
                )

            )

            SectionDescription(
                text = stringResource(R.string.today_is_donate_with_little, currentDay),
                style = MaterialTheme.typography.titleMedium.copy(
                    color = MaterialTheme.colorScheme.onPrimaryContainer,
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 20.sp
                )

            )
        }

        Button(
            onClick = onDonateClick,
            modifier = Modifier
                .size(64.dp, 48.dp)
                .pressScale(interaction),
            interactionSource = interaction,
            shape = CircleShape,
            contentPadding = PaddingValues(
                0.dp
            )
        ) {
            Text(
                text = stringResource(R.string.donate),
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,


                )
        }


    }
}

@Preview(showSystemUi = true, showBackground = true, locale = "ar")
@Composable
private fun DayBannerPreview() {
    TawasolTheme {
        DayBanner(
            currentDay = "الجمعة",
            onDonateClick = {}
        )
    }
}

@Preview(
    showSystemUi = true, showBackground = true, locale = "ar",
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
private fun DayBannerNightPreview() {
    TawasolTheme {
        DayBanner(currentDay = "الجمعة", onDonateClick = {})
    }
}

