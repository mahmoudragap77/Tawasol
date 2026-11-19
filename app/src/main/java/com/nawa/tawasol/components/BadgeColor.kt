package com.nawa.tawasol.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.nawa.tawasol.data.ProjectType

@Composable
fun badgeColor(type : ProjectType) : Pair<Color,Color>{
    val colors = MaterialTheme.colorScheme
    return when(type){
        ProjectType.Monthly -> colors.primaryContainer to colors.onPrimaryContainer
        ProjectType.Seasonal ->  colors.tertiaryContainer to colors.tertiary
        ProjectType.FundingGoal ->  colors.surfaceVariant to colors.onSurfaceVariant
    }
}