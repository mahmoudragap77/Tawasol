package com.nawa.tawasol.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun ProjectPaymentCard(modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier.fillMaxSize()
            .clip(CutCornerShape(topStart = 16.dp, topEnd = 16.dp))
            .background(MaterialTheme.colorScheme.onSecondary)

    ) {

    }
}

@Preview(showSystemUi = true)
@Composable
private fun ProjectPaymentCardPreview() {
    ProjectPaymentCard()
}