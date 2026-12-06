package com.nawa.tawasol.components

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.R
import com.nawa.tawasol.ui.theme.TawasolTheme

@Composable
fun DonationsSummaryCard(
    amount: Int,
    projectCount: Int,
    donationCount: Int,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .background(
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surface
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {

            SectionDescription(
                text = stringResource(R.string.all_your_donation_this_year),
                style = MaterialTheme.typography.titleMedium.copy(
                    color = MaterialTheme.colorScheme.onSurface
                )
            )
            Spacer(modifier = Modifier.height(8.dp))

            SectionDescription(
                text = stringResource(R.string.total_amount_egp, amount),
                style = MaterialTheme.typography.titleLarge.copy(
                    color = MaterialTheme.colorScheme.onSurface
                )

            )

            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Box(
                    modifier = Modifier
                        .width(100.dp)
                        .background(
                            MaterialTheme.colorScheme.onSurface,
                            shape = RoundedCornerShape(16.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    SectionDescription(
                        text = stringResource(R.string.projects_count, projectCount),
                        style = MaterialTheme.typography.titleSmall.copy(
                            color = MaterialTheme.colorScheme.surface,
                            fontWeight = FontWeight.Thin
                        )
                    )
                }
                Box(
                    modifier = Modifier
                        .width(100.dp)
                        .background(
                            MaterialTheme.colorScheme.onSurface,
                            shape = RoundedCornerShape(16.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    SectionDescription(
                        text = stringResource(R.string.donations, donationCount),
                        style = MaterialTheme.typography.titleSmall.copy(
                            color = MaterialTheme.colorScheme.surface,
                            fontWeight = FontWeight.Thin
                        )
                    )
                }
            }

        }

    }
}


@Preview(showSystemUi = true, locale = "ar")
@Composable
private fun DonationsSummaryCardPreview() {
    TawasolTheme {
        DonationsSummaryCard(
            amount = 500,
            donationCount = 5,
            projectCount = 7
        )
    }
}

@Preview(
    showSystemUi = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
private fun DonationsSummaryCardDarkPreview() {
    TawasolTheme {
        DonationsSummaryCard(
            amount = 10000,
            donationCount = 5,
            projectCount = 9
        )
    }
}