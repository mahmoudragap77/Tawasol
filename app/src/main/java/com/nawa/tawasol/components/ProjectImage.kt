package com.nawa.tawasol.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.R
import com.nawa.tawasol.ui.theme.TawasolTheme


@Composable
fun ProjectImage(
    painter: Painter,
    description: String,
    onBackClick: () -> Unit,
    onShareClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(240.dp),
    ) {
        Image(
            painter = painter,
            contentDescription = description,
            contentScale = ContentScale.Crop,
            modifier = Modifier.fillMaxSize()
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {

            HeaderIcon(
                painter = painterResource(R.drawable.arrow_right),
                description = stringResource(R.string.back),
                onClick = onBackClick
            )
            HeaderIcon(
                painter = painterResource(R.drawable.share),
                description = stringResource(R.string.share),
                onClick = onShareClick
            )


        }


    }
}

@Preview(showSystemUi = true)
@Composable
private fun ProjectImagePreview() {
    TawasolTheme {
        ProjectImage(
            painterResource(R.drawable.kafala),
            description = "Kafala Project",
            onBackClick = {},
            onShareClick = {},
        )
    }

}