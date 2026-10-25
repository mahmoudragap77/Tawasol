package com.nawa.tawasol.composables

import android.R.attr.text
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.nawa.tawasol.R


@Composable
fun ProjectsScreen(modifier: Modifier = Modifier.fillMaxSize(), onClick : (id :Int) -> Unit) {

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Button(
            onClick = { onClick(5) },
            modifier = Modifier
        ) {
            Text(
                text = stringResource(R.string.Projects)
            )
        }
    }

}

@Preview(showSystemUi = true)
@Composable
private fun ProjectsScreenPreview() {

    ProjectsScreen( onClick = {})
}