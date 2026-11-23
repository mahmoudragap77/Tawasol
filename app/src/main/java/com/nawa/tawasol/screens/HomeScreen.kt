package com.nawa.tawasol.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.nawa.tawasol.R
import com.nawa.tawasol.ui.theme.TawasolTheme


@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
) {

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(R.string.home),
        )
    }

}

@Preview(showSystemUi = true)
@Composable
private fun HomeScreenPreview() {
    TawasolTheme {
        HomeScreen()
    }

}