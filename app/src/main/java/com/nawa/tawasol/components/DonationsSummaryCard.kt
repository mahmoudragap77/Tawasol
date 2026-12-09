package com.nawa.tawasol.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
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
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(colors.primary)
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = stringResource(R.string.donations_total_label),
            style = MaterialTheme.typography.titleLarge,
            color = colors.onPrimary,
        )
        Text(
            text = stringResource(R.string.total_amount_egp, amount),
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
            color = colors.onPrimary,
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            SummaryPill(text = stringResource(R.string.projects_count, projectCount))
            SummaryPill(text = stringResource(R.string.donations_count, donationCount))
        }
    }
}

@Composable
private fun SummaryPill(
    text: String,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme

    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.Medium,
        color = colors.onSurface,
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(colors.surface)
            .padding(horizontal = 12.dp, vertical = 4.dp),
    )
}

@Preview(locale = "ar", showBackground = true, showSystemUi = true)
@Composable
private fun DonationsSummaryCardPreview() {
    TawasolTheme {
        DonationsSummaryCard(amount = 550, projectCount = 2, donationCount = 2)
    }
}