package com.nawa.tawasol.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.ui.theme.TawasolTheme


@Composable
fun ProgressIndicator(
    currentProgress: Float,
    modifier: Modifier = Modifier,
    color: Color = MaterialTheme.colorScheme.primary
) {

    LinearProgressIndicator(
        modifier = modifier
            .fillMaxWidth()
            .height(6.dp),
        trackColor = MaterialTheme.colorScheme.outlineVariant,
        color = color,
        gapSize = 0.dp,
        progress = { currentProgress },
        drawStopIndicator = {}

    )
}

@Preview(showSystemUi = true, locale = "ar")
@Composable
private fun ProgressIndicatorPreview() {
    TawasolTheme {
        ProgressIndicator(0.50f)
    }
}