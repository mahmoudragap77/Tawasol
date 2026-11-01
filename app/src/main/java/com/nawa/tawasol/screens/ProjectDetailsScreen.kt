package com.nawa.tawasol.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview


@Composable
fun ProjectDetailsScreen(id: Int,modifier: Modifier = Modifier) {


        Text(
            text = "${projects[id].title}"
        )
}

@Preview
@Composable
private fun ProjectDetailsScreenPreview() {
    ProjectDetailsScreen(id = 30)
}