package com.nawa.tawasol.composables

import android.R.attr.text
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview


@Composable
fun ProjectsScreen(id :Int ,modifier: Modifier = Modifier.fillMaxSize(), onClick : (id :Int) -> Unit) {

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = { onClick },
            modifier = modifier
        ) {
            Text(
                text = "Projects Screen"
            )
        }
    }

}

@Preview(showSystemUi = true)
@Composable
private fun ProjectsScreenPreview() {

    ProjectsScreen(id = 0, onClick = {})
}