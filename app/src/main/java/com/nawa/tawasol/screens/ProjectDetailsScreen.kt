package com.nawa.tawasol.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.nawa.tawasol.R
import com.nawa.tawasol.components.ProjectImage
import com.nawa.tawasol.data.Project
import com.nawa.tawasol.data.ProjectType


@Composable
fun ProjectDetailsScreen(
    itemId: Int,
    projects: List<Project>,
    modifier: Modifier = Modifier
) {
    val project = projects.first { it.id == itemId }


    Column(
        modifier = modifier.fillMaxSize()
    ) {
        ProjectImage(
            painter = painterResource(R.drawable.kafala),
            description = stringResource(project.description)
        )

    }


}

@Preview(showSystemUi = true, showBackground = true)
@Composable
private fun ProjectDetailsScreenPreview() {
    ProjectDetailsScreen(
        1, listOf(
            Project(
                id = 1,
                title = R.string.orphan_kafala,
                description = R.string.kafala_description,
                type = ProjectType.Monthly,
                badge = R.string.monthly
            )
        )
    )
}