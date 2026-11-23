package com.nawa.tawasol.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.R
import com.nawa.tawasol.data.Project
import com.nawa.tawasol.data.ProjectType
import com.nawa.tawasol.ui.theme.TawasolTheme
import kotlin.math.roundToInt


@Composable
fun DonationPlaceCard(project: Project, modifier: Modifier = Modifier) {
    val beneficiaries = (project.beneficiariesPercent * 100).roundToInt()
    val operations = 100 - beneficiaries
    SectionTitle(
        text = stringResource(R.string.where_your_donation_goes)
    )
    Card(
        modifier = modifier
            .fillMaxWidth()
        ,
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                SectionDescription(
                    text = stringResource(R.string.for_charity)
                )
                SectionDescription(
                    text = stringResource(R.string.percent, beneficiaries)
                )
            }
            Spacer(modifier = Modifier.padding(vertical = 2.dp))

            ProgressIndicator(
                currentProgress = beneficiaries/100f,

                )
            Spacer(modifier = Modifier.padding(vertical = 4.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                SectionDescription(
                    text = stringResource(R.string.expenses_management)
                )
                SectionDescription(
                    text = stringResource(R.string.percent, operations)
                )
            }
            Spacer(modifier = Modifier.padding(vertical = 2.dp))

            ProgressIndicator(
                currentProgress = operations/100f,
                color = MaterialTheme.colorScheme.tertiary
            )
        }
    }
}

@Preview(showSystemUi = true, locale = "ar")
@Composable
private fun DonationPlaceCardPreview() {
    TawasolTheme {
        DonationPlaceCard(
            project = Project(
                id = 0,
                badge = R.string.monthly,
                title = R.string.orphan_kafala,
                description = R.string.kafala_description,
                type = ProjectType.Monthly,
            ),
        )
    }
}