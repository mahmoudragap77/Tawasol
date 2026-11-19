package com.nawa.tawasol.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.R
import com.nawa.tawasol.components.AmountSelectorCard
import com.nawa.tawasol.components.DonateBottomBar
import com.nawa.tawasol.components.DonationPlaceCard
import com.nawa.tawasol.components.InfoSection
import com.nawa.tawasol.components.PrivacyNoteCard
import com.nawa.tawasol.components.ProjectImage
import com.nawa.tawasol.components.ProjectInfoHeader
import com.nawa.tawasol.components.RegistrationNote
import com.nawa.tawasol.data.Project
import com.nawa.tawasol.data.projects
import com.nawa.tawasol.ui.theme.TawasolTheme


@Composable
fun ProjectDetailsScreen(
    project: Project,
    selectedAmount: Int,
    onAmountSelected: (Int) -> Unit,
    onBackClick: () -> Unit,
    onShareClick: () -> Unit,
    onDonateClick: (Int) -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Scaffold(
        modifier = modifier,
        bottomBar = {
            DonateBottomBar(
                selectedAmount = selectedAmount,
                onDonateClick = onDonateClick,
                onSaveClick = onSaveClick
            )
        }
    ) { innerPadding ->
        Column(
            modifier = modifier
                .padding(innerPadding)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            ProjectImage(
                painter = painterResource(R.drawable.kafala),
                description = stringResource(project.title),
                onBackClick = onBackClick,
                onShareClick = onShareClick

            )
            Column (
                modifier = Modifier
                    .fillMaxWidth()
                    .offset(y = (-16).dp)
                    .clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
                    .background(MaterialTheme.colorScheme.background)
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                    ProjectInfoHeader(project = project)
                    AmountSelectorCard(
                        projectTitle = stringResource(project.title),
                        subtitle = stringResource(R.string.amount_stop_anytime),
                        selectedAmount = selectedAmount,
                        onAmountSelected = onAmountSelected
                    )
                InfoSection(
                    text = stringResource(R.string.about,stringResource(project.title)),
                    description = stringResource(project.description)
                )
                DonationPlaceCard(
                    project=project
                )
                PrivacyNoteCard()
                RegistrationNote()


            }
        }
    }

        }
    }
}


@Preview(showSystemUi = true, showBackground = true, locale = "ar")
@Composable
private fun ProjectDetailsScreenPreview() {
    TawasolTheme {
        ProjectDetailsScreen(
            project = projects.first(),
            selectedAmount = 500,
            onAmountSelected = { },
            onBackClick = {},
            onShareClick = {},
            onDonateClick = { },
            onSaveClick = {},
        )
    }


}