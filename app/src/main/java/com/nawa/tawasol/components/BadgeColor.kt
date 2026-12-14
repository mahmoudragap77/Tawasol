package com.nawa.tawasol.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.R
import com.nawa.tawasol.data.Project
import com.nawa.tawasol.data.ProjectType
import com.nawa.tawasol.ui.theme.TawasolTheme

@Composable
fun badgeColor(type: ProjectType): Pair<Color, Color> {
    val colors = MaterialTheme.colorScheme
    return when (type) {
        ProjectType.Monthly -> colors.primaryContainer to colors.onPrimaryContainer
        ProjectType.Seasonal -> colors.tertiaryContainer to colors.tertiary
        ProjectType.FundingGoal -> colors.surfaceVariant to colors.onSurfaceVariant
    }
}


@Composable
fun BadgeBox(
    project: Project,
    modifier: Modifier = Modifier
) {

    val (container, content) = badgeColor(project.type)

    Row(
        modifier = modifier
            .clip(RoundedCornerShape(50))
            .background(container)
            .padding(horizontal = 12.dp, vertical = 4.dp),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            painter = painterResource(R.drawable.moon),
            contentDescription = null,
            tint = content,
            modifier = Modifier.size(16.dp)
        )
        Text(
            text = stringResource(project.badge),
            style = MaterialTheme.typography.labelMedium.copy(
                fontWeight = FontWeight.Bold,
                color = content
            ),
        )

    }
}

@Preview(showSystemUi = true, locale = "ar")
@Composable
private fun BadgeBoxPreview() {
    TawasolTheme {
        BadgeBox(
            project = Project(
                id = 1,
                badge = R.string.goal,
                title = R.string.full_charity_hospital,
                description = R.string.full_charity_hospital_description,
                type = ProjectType.FundingGoal,
                raised = 2000,
                goal = 50000, categoryId = 5
            ),
        )
    }
}