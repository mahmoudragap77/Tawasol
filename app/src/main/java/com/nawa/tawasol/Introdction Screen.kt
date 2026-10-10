package com.nawa.tawasol

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


@Composable
fun IntroductionScreen(modifier: Modifier = Modifier) {

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(top = 12.dp),
            horizontalArrangement = Arrangement.Start

        ) {
            Image(

                painter = painterResource(id = R.mipmap.ic_launcher),
                contentDescription = stringResource(R.string.charity_logo),
                alignment = Alignment.CenterEnd,

            )

            Text(
                text = stringResource(R.string.name),
                modifier = Modifier
                    .padding(start = 8.dp)
                    .align(Alignment.CenterVertically)
                    .weight(3f),
                fontWeight = FontWeight.Bold,
                fontSize = 24.sp,
                fontFamily = FontFamily(Font(R.font.ibmfont)),
                textAlign = TextAlign.Start,
            )

            Text(
                text = stringResource(R.string.skip),
                modifier = Modifier
                    .padding(start = 8.dp)
                    .align(Alignment.CenterVertically)
                    .weight(1f),
                fontWeight = FontWeight.SemiBold,
                fontFamily = FontFamily(Font(R.font.ibmfont)),
                textAlign = TextAlign.Center,
            )
        }
    }

}

@Preview(showSystemUi = true)
@Composable
private fun IntroductionScreenPreview() {
    IntroductionScreen()
}