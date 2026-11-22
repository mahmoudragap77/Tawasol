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


@Composable
fun DonationPlaceCard(project: Project, modifier: Modifier = Modifier) {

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
                    text = "${(project.beneficiariesPercent)*100}%"
                )
            }
            Spacer(modifier = Modifier.padding(vertical = 2.dp))

            ProgressIndicator(
                currentProgress = project.beneficiariesPercent,

                )
            Spacer(modifier = Modifier.padding(vertical = 4.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                SectionDescription(
                    text = stringResource(R.string.expanses_management)
                )
                SectionDescription(
                    text = "${String.format("%.1f",(1-project.beneficiariesPercent)*100)}%"
                )
            }
            Spacer(modifier = Modifier.padding(vertical = 2.dp))

            ProgressIndicator(
                currentProgress = 1-project.beneficiariesPercent,
                color = MaterialTheme.colorScheme.tertiary
            )
        }
    }
}

@Preview(showSystemUi = true, locale = "ar")
@Composable
private fun DonationPlaceCardPreview() {
    DonationPlaceCard(
        project =  Project(
            id = 0,
            badge = R.string.monthly,
            title = R.string.orphan_kafala,
            description = R.string.kafala_description,
            type = ProjectType.Monthly,
        ),
    )
}