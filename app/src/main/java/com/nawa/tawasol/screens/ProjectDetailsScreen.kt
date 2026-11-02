package com.nawa.tawasol.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.nawa.tawasol.data.Project


@Composable
fun ProjectDetailsScreen(
    itemId: Int,
    projects: List<Project>,
    modifier: Modifier = Modifier
) {
    val project = projects.firstOrNull { it.id == itemId }


    if (project != null) {
        Text(text = stringResource(project.title))
        Text(text = stringResource(project.description))
    } else {
        Text(text = "Project not found")
    }
}

@Preview
@Composable
private fun ProjectDetailsScreenPreview() {
    ProjectDetailsScreen(30, listOf())
}