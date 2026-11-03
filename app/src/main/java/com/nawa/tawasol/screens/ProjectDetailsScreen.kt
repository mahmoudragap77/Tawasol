package com.nawa.tawasol.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.nawa.tawasol.R
import com.nawa.tawasol.data.Project
import com.nawa.tawasol.data.ProjectType


@Composable
fun ProjectDetailsScreen(
    itemId: Int,
    projects: List<Project>,
    modifier: Modifier = Modifier
) {
    val project = projects.firstOrNull { it.id == itemId }


    if (project != null) {
        Box (
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center,

        ){
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = stringResource(project.title))
                Text(text = stringResource(project.description))
            }
        }
    } else {
        Text(text = stringResource(R.string.project_not_found))
    }
}

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun ProjectDetailsScreenPreview() {
    ProjectDetailsScreen(1, listOf(
        Project(
            id = 1,
            title = R.string.orphan_kafala,
            description = R.string.kafala_description,
            type = ProjectType.Monthly,
            badge = R.string.monthly
        )
    ))
}