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
import com.nawa.tawasol.R
import com.nawa.tawasol.components.ProjectCard
import com.nawa.tawasol.data.Project
import com.nawa.tawasol.data.ProjectType

val projects = listOf(
    Project(
        id = 0,
        badge = R.string.monthly,
        title = R.string.orphan_kafala,
        description = R.string.kafala_description,
        type = ProjectType.Monthly,
    ),
    Project(
        id = 1,
        badge = R.string.monthly,
        title = R.string.food_bag,
        description = R.string.food_bag_Description,
        type = ProjectType.Monthly,
    ),
    Project(
        id = 2,
        badge = R.string.season,
        title = R.string.winter_blanket,
        description = R.string.winter_blanket_description,
        type = ProjectType.Seasonal,
    ),
    Project(
        id = 3,
        badge = R.string.monthly,
        title = R.string.patient_card,
        description = R.string.patient_card_description,
        type = ProjectType.Monthly,
    ),
    Project(
        id = 4,
        badge = R.string.gaol,
        title = R.string.full_charity_hospital,
        description = R.string.full_charity_hospital_description,
        type = ProjectType.FundingGoal,
    ),
)
@Composable
fun ProjectsScreen(modifier: Modifier = Modifier.fillMaxSize(), onClick : (id :Int) -> Unit) {


    LazyColumn(
        modifier = Modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp),
        contentPadding = PaddingValues( horizontal = 20.dp),

    ) {
          items(projects){project->
              ProjectCard(
                  category = project.type,
                  badge = project.badge,
                  title = stringResource(id = project.title),
                  description = stringResource(id = project.description),
                  onClick = {onClick(project.id)}
              )
          }
    }

}

@Preview(showSystemUi = true, locale = "ar")
@Composable
private fun ProjectsScreenPreview() {

    ProjectsScreen( onClick = {})
}