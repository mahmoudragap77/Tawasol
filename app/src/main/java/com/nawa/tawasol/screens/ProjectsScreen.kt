package com.nawa.tawasol.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.R
import com.nawa.tawasol.components.ProjectCard
import com.nawa.tawasol.data.Project
import com.nawa.tawasol.data.projects
import com.nawa.tawasol.ui.theme.TawasolTheme


@Composable
fun ProjectsScreen(
    modifier: Modifier = Modifier.fillMaxSize(),
    projectList: List<Project>,
    onClick: (id: Int) -> Unit
) {

    Column(modifier = modifier) {
        Text(
            text = stringResource(R.string.projects_list),
            style = MaterialTheme.typography.headlineSmall.copy(
                color = MaterialTheme.colorScheme.onSurface
            ),
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Start ,
            modifier = Modifier.padding(horizontal = 20.dp)
        )

        LazyColumn(
            modifier = Modifier,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(horizontal = 20.dp, vertical = 16.dp),

            ) {


            items(
                projectList,
                key = { it.id }
            ) { project ->

                ProjectCard(
                    category = project.type,
                    badge = project.badge,
                    title = stringResource(project.title),
                    description = stringResource(project.description),
                    raised = project.raised,
                    goal = project.goal,
                    onClick = { onClick(project.id) }
                )

            }
        }
    }

}

@Preview(showSystemUi = true, locale = "ar")
@Composable
private fun ProjectsScreenPreview() {
    TawasolTheme {
        ProjectsScreen(onClick = {}, projectList = projects)
    }
}