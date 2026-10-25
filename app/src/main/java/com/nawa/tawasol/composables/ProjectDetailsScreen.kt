package com.nawa.tawasol.composables

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview


@Composable
fun ProjectDetailsScreen(modifier: Modifier = Modifier) {

    Text(
        text = "Project Details"
    )
}

@Preview
@Composable
private fun ProjectDetailsScreen() {
    ProjectDetailsScreen()
}