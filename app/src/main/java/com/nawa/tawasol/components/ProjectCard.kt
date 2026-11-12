package com.nawa.tawasol.components

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nawa.tawasol.R
import com.nawa.tawasol.data.ProjectType
import com.nawa.tawasol.ui.theme.TawasolTheme


@Composable
fun ProjectCard(
    modifier: Modifier = Modifier,
    category: ProjectType,
    title: String,
    description: String ="",
    badge: Int,
    raised:Int? = null,
    goal:Int?=null,
    onClick: () -> Unit = {},
) {
    val progress = if (raised != null && goal != null && goal > 0f) {
        (raised.toFloat() / goal).coerceIn(0f, 1f)
    } else {
        0f // default to 0 if values are missing or invalid
    }

     val (container ,content ) = badgeColor(category)

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .height(120.dp)
                .clip(RoundedCornerShape(18.dp))
                .clickable(onClick = onClick)
                ,
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surface
            ),
            border = BorderStroke(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outlineVariant
            ),
            elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Image(
                    painter = painterResource(id = R.drawable.kafala),
                    contentDescription = null,
                    modifier = Modifier
                        .size(88.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Crop,
                    alignment = Alignment.CenterEnd
                )

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .padding(start = 16.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(container)
                            .padding(horizontal = 12.dp, vertical = 4.dp)
                    ) {

                        Text(
                            text = stringResource( badge),
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = content
                            ),
                        )
                    }



                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontSize = 16.sp
                        ),
                        overflow = TextOverflow.Ellipsis,
                        maxLines = 1
                    )

                    Spacer(modifier = Modifier.height(2.dp))

                    if (raised !=null &&goal != null){
                       Column(modifier = Modifier
                           .fillMaxWidth()
                           .padding(top = 4.dp)) {
                           ProgressIndicator(currentProgress = progress )
                           Text(
                               text = stringResource(R.string.raised_of_goal, raised, goal),
                               fontSize = 12.sp,
                               color = MaterialTheme.colorScheme.onSurfaceVariant
                           )
                       }
                    }
                    else{
                        Text(
                            text = description,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            ,
                            overflow = TextOverflow.Ellipsis,
                            maxLines = 1
                        )
                    }


                }




            }
        }
    }

@Composable
fun badgeColor(type : ProjectType) : Pair<Color,Color>{
    val colors = MaterialTheme.colorScheme
    return when(type){
        ProjectType.Monthly -> colors.primaryContainer to colors.onPrimaryContainer
        ProjectType.Seasonal ->  colors.tertiaryContainer to colors.tertiary
        ProjectType.FundingGoal ->  colors.surfaceVariant to colors.onSurfaceVariant
    }
}

@Preview(showBackground = true, showSystemUi = true, locale = "ar")
@Composable
private fun ProjectCardMonthlyPreview() {
    TawasolTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            ProjectCard(
                category = ProjectType.Monthly,
                title = "كفالة شهرية",
                description = "كفالة ماديه ومعنوية للايتام",
                badge = R.string.monthly
            )
        }
    }
}
@Preview(showBackground = true, showSystemUi = true, locale = "ar")
@Composable
private fun ProjectCardSeasonPreview() {
    TawasolTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            ProjectCard(
                category = ProjectType.Seasonal,
                title = "كفالة شهرية",
                description = "كفالة ماديه ومعنوية للايتام",
                badge = R.string.season_project
            )
        }
    }
}
@Preview(showBackground = true, showSystemUi = true, locale = "ar",
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
private fun ProjectCardGoalPreview() {
    TawasolTheme {
        Box(modifier = Modifier.padding(16.dp)) {
            ProjectCard(
                category = ProjectType.FundingGoal,
                title = "مستشفي خيرية",
                badge = R.string.goal,
                raised = 4000,
                goal = 8500
            )
        }
    }
}
