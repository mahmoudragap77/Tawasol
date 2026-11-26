package com.nawa.tawasol.components

import android.content.res.Configuration
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.R
import com.nawa.tawasol.data.Project
import com.nawa.tawasol.data.ProjectType
import com.nawa.tawasol.ui.theme.TawasolTheme


@Composable
fun FeatureProjectCard(project: Project, modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
        ) {
            Image(
                painter = painterResource(R.drawable.kafala),
                contentDescription = stringResource(R.string.kafala_description),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxWidth(),
            )
            BadgeBox(
                project = project,
                modifier = Modifier.padding(12.dp)
            )
        }

        SectionTitle(
            text = stringResource(project.title)
        )
        SectionDescription(
            text = stringResource(project.description)
        )


    }
}

@Preview(showSystemUi = true, locale = "ar")
@Composable
private fun FeatureProjectCardLightPreview() {
    TawasolTheme {
        FeatureProjectCard(
            project = Project(
                id = 0,
                badge = R.string.monthly,
                title = R.string.orphan_kafala,
                description = R.string.kafala_description,
                type = ProjectType.Monthly,
            )
        )
    }
}

@Preview(
    showSystemUi = true, locale = "ar",
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
private fun FeatureProjectCardDarkPreview() {
    TawasolTheme {
        FeatureProjectCard(
            project = Project(
                id = 4,
                badge = R.string.goal,
                title = R.string.full_charity_hospital,
                description = R.string.full_charity_hospital_description,
                type = ProjectType.FundingGoal,
                raised = 2000,
                goal = 50000
            ),
        )
    }
}

