package com.nawa.tawasol.components

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.R
import com.nawa.tawasol.ui.theme.TawasolTheme
import java.time.LocalDate

@Composable
fun ActiveSponsorshipCard(
    nextDate: LocalDate,
    amount: Int,
    projectTitle: String,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(
                color = MaterialTheme.colorScheme.surface
            )
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(
                        color = MaterialTheme.colorScheme.secondaryContainer
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.repeat),
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.onSecondaryContainer
                )
            }
            Column(
                modifier = Modifier.weight(2f)
            ) {
                InfoSection(
                    text = projectTitle,
                    description = stringResource(
                        R.string.egp_next_date,
                        projectTitle,
                        amount,
                        nextDate
                    )
                )
            }

            SectionTitle(
                text = stringResource(R.string.stop),
                modifier = Modifier
            )
        }
    }
}


@Preview(showSystemUi = true)
@Composable
private fun ActiveSponsorshipCardPreview() {
    TawasolTheme {
        ActiveSponsorshipCard(
            amount = 1500,
            projectTitle = "Winter blanket for need",
            nextDate = LocalDate.now()
        )
    }
}

@Preview(
    showSystemUi = true, locale = "ar",
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
private fun ActiveSponsorshipCardDarkPreview() {


    TawasolTheme {
        ActiveSponsorshipCard(
            amount = 1500,
            projectTitle = "بطانية الشتاء للمحتاجين",
            nextDate = LocalDate.of(2027, 5, 6)
        )
    }
}