package com.nawa.tawasol.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.components.ProjectCard
import com.nawa.tawasol.components.ProjectCardWithGoal
import com.nawa.tawasol.data.Project
import com.nawa.tawasol.data.ProjectType


@Composable
fun ProjectsScreen(
    modifier: Modifier = Modifier.fillMaxSize(),
    projectList: List<Project>,
    onClick: (id: Int) -> Unit
) {


    LazyColumn(
        modifier = Modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),

        ) {
        items(
            projectList,
            key = { projectList -> projectList.id }
        ) { projectList ->
            when (projectList.type) {
                ProjectType.Monthly -> ProjectCard(
                    category = projectList.type,
                    badge = projectList.badge,
                    title = stringResource(id = projectList.title),
                    description = stringResource(id = projectList.description),
                    onClick = { onClick(projectList.id) }
                )

                ProjectType.Seasonal -> ProjectCard(
                    category = projectList.type,
                    badge = projectList.badge,
                    title = stringResource(id = projectList.title),
                    description = stringResource(id = projectList.description),
                    onClick = { onClick(projectList.id) }
                )

                ProjectType.FundingGoal -> ProjectCardWithGoal(
                    category = projectList.type,
                    badge = projectList.badge,
                    title = stringResource(id = projectList.title),
                    raised = projectList.raised,
                    goal = projectList.goal,
                    onClick = { onClick(projectList.id) }
                )
            }

        }
    }

}

@Preview(showSystemUi = true, locale = "ar")
@Composable
private fun ProjectsScreenPreview() {

    ProjectsScreen(onClick = {}, projectList = listOf())
}