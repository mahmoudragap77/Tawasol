package com.nawa.tawasol.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.nawa.tawasol.R
import com.nawa.tawasol.components.DonationSheetRoute
import com.nawa.tawasol.data.DEFAULT_AMOUNT
import com.nawa.tawasol.data.Project
import com.nawa.tawasol.data.projects
import com.nawa.tawasol.ui.theme.TawasolTheme


@Composable
fun ProjectDetailsScreenRoute(
    itemId: Int,
    projects: List<Project>,
    onBackClick: () -> Unit,
    onShareClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val project = remember(itemId, projects) { projects.firstOrNull { it.id == itemId } }
    var selectedAmount by rememberSaveable { mutableIntStateOf(DEFAULT_AMOUNT) }
    var showDonationSheet by rememberSaveable { mutableStateOf(false) }

    if (project != null) {
        ProjectDetailsScreen(
            project = project,
            selectedAmount = selectedAmount,
            onAmountSelected = { selectedAmount = it },
            onBackClick = onBackClick,
            onShareClick = onShareClick,
            modifier = modifier,
            onDonateClick = { showDonationSheet = true },
            onSaveClick = {}
        )
        if (showDonationSheet) {
            DonationSheetRoute(
                projectName = stringResource(project.title),
                initialAmount = selectedAmount,
                onDismiss = { showDonationSheet = false }
            )
        }
    } else {
        Column(
            modifier = modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.project_not_found)
            )
        }

    }


}

@Preview(showSystemUi = true, showBackground = true, locale = "ar")
@Composable
private fun ProjectDetailsScreenRoutePreview() {
    TawasolTheme {
        ProjectDetailsScreenRoute(
            projects = projects,
            itemId = 1,
            onBackClick = {},
            onShareClick = {}

        )
    }


}