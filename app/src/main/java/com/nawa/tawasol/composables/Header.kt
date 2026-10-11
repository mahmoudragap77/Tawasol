package com.nawa.tawasol.composables

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.CutCornerShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.focusModifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nawa.tawasol.R
import com.nawa.tawasol.ui.theme.Primary
import com.nawa.tawasol.ui.theme.PrimaryContainer
import com.nawa.tawasol.ui.theme.Surface
import com.nawa.tawasol.ui.theme.TextPrimary
import com.nawa.tawasol.ui.theme.TextTertiary


@Composable
fun ApplicationHeader(modifier: Modifier = Modifier.fillMaxWidth()) {

    Column {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp)
        ) {
            Image(
                painter = painterResource(R.mipmap.ic_launcher_round),
                contentDescription = "Charity Logo",
                modifier = Modifier
                    .size(44.dp),
                alignment = Alignment.CenterStart,
            )

            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.weight(3f)
            ) {

                TextHeader(
                    text = stringResource(R.string.alsalam_aliekum),
                    fontSize = 13.sp,
                )
              

                Text(
                    text = stringResource(R.string.tawasol_charity),
                    textAlign = TextAlign.Center,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary,
                    fontFamily = FontFamily(Font(R.font.ibmfont))
                )
            }

            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(48.dp)
                    .clip(CircleShape)
                    .background(Surface),

                ) {
                Icon(
                    painter = painterResource(R.drawable.bell),
                    contentDescription = "Notification Icon",
                    tint = Primary,
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        TextHeader(
            text = stringResource(R.string.shoha_mansoura_egypt),
            fontSize = 13.sp,
            modifier = Modifier.padding(top = 4.dp)
        )

        Box(
            contentAlignment = Alignment.Center,
            modifier= Modifier
                .fillMaxWidth()
                .height(80.dp)
                .padding(top = 8.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(PrimaryContainer),
        ){
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp)
            ) {
                Column(
                    horizontalAlignment = Alignment.Start,
                    verticalArrangement = Arrangement.Center,
                    modifier = Modifier.weight(1f)
                ) {

                    TextDonationCard(
                        text = stringResource(R.string.friday),
                        fontSize = 12.sp,
                    )
                    TextDonationCard(
                        text = stringResource(R.string.friday_donate_little_is_enough),
                        fontSize = 16.sp,
                    )


                }
            }

            Button(
                onClick ={},
                modifier = Modifier
                    .align(Alignment.CenterEnd)
                    .padding(end = 12.dp),
                colors = ButtonDefaults.buttonColors(Primary)
            ) {
                Text(
                    text = stringResource(R.string.donate),
                    fontSize = 14.sp,
                    color = Surface,
                    fontWeight = FontWeight.Bold,
                   fontFamily =FontFamily(Font(R.font.ibmfont))
                )
            }
        }

    }
}

@Composable
fun TextHeader(text: String, fontSize: TextUnit, modifier: Modifier = Modifier){
    Text(
        text = text,
        textAlign = TextAlign.Center,
        fontSize = fontSize,
        color = TextTertiary,
        fontFamily = FontFamily(Font(R.font.ibmfont)),
        modifier = modifier
    )
    
}
@Composable
fun TextDonationCard(text: String, fontSize: TextUnit, modifier: Modifier = Modifier){
    Text(
        text = text,
        textAlign = TextAlign.Center,
        fontSize = fontSize,
        color = Primary,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily(Font(R.font.ibmfont)),
        modifier=modifier
    )

}
@Preview(showSystemUi = true, showBackground = true, locale = "ar")
@Composable
private fun ApplicationHeaderPreview() {
    ApplicationHeader()
}