package com.nawa.tawasol.composables

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.colorspace.WhitePoint
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nawa.tawasol.R
import com.nawa.tawasol.ui.theme.Primary
import com.nawa.tawasol.ui.theme.Surface
import com.nawa.tawasol.ui.theme.WarningContainer
import com.nawa.tawasol.ui.theme.WarningText

@Composable
fun DonationCard(modifier: Modifier = Modifier) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(
                448.dp,
            )
            .background(Surface)
            .clip(RoundedCornerShape(8.dp)),
    ) {

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
                .clip(RoundedCornerShape(8.dp))
        ) {
            Image(
                painter = painterResource(R.drawable.kafala),
                contentDescription = "kafala img",
                modifier = Modifier
                    .fillMaxSize(),
                contentScale = ContentScale.Crop
            )

            Row(
                modifier = Modifier
                    .padding(8.dp)
                    .size(width = 104.dp, height = 20.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(WarningContainer),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Icon(
                    painter = painterResource(R.drawable.moon),
                    contentDescription = "Moon Helal",
                    tint = WarningText,
                    modifier = Modifier.size(12.dp)
                )
                Text(
                    text = stringResource(R.string.season_project),
                    fontSize = 12.sp,
                    color = WarningText,
                    fontWeight = FontWeight.ExtraBold,
                    fontFamily = FontFamily(Font(R.font.ibmfont)),
                )
            }
        }

        Text(
            text = stringResource(R.string.winter_blanket_for_need),
            fontSize = 18.sp,
            color = Primary,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = FontFamily(Font(R.font.ibmfont)),
            modifier = Modifier.padding(start = 8.dp, top = 160.dp)
        )

        Text(
            text = stringResource(R.string.Info),
            fontSize = 12.sp,
            color = Primary,
            fontWeight = FontWeight.Normal,
            fontFamily = FontFamily(Font(R.font.ibmfont)),
            modifier = Modifier.padding(start = 8.dp, top = 186.dp)
        )
    }
}

@Preview(showSystemUi = true, locale = "ar")
@Composable
private fun DonationCardPreview() {
    DonationCard()
}