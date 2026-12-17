package com.nawa.tawasol.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.R
import com.nawa.tawasol.components.AboutSection
import com.nawa.tawasol.components.IconTextRow
import com.nawa.tawasol.components.OutlinedInfoCard
import com.nawa.tawasol.components.RegistrationCard
import com.nawa.tawasol.components.ScreenHeader
import com.nawa.tawasol.components.pressScale
import com.nawa.tawasol.data.AboutInfo
import com.nawa.tawasol.data.aboutInfo
import com.nawa.tawasol.ui.theme.TawasolTheme

@Composable
fun AboutScreen(
    info: AboutInfo,
    onBackClick: () -> Unit,
    onCallClick: () -> Unit,
    onWhatsAppClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    val interaction = remember { MutableInteractionSource() }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        ScreenHeader(
            title = stringResource(R.string.more_about),
            onBackClick = onBackClick
        )

        Row(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(info.logo),
                contentDescription = stringResource(R.string.charity_logo),
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
            )
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = stringResource(info.name),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = colors.onSurface
                )
                Text(
                    text = stringResource(info.location),
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.onSurfaceVariant
                )
            }
        }

        RegistrationCard(
            title = stringResource(info.registrationTitle),
            subtitle = stringResource(info.registrationNumber)
        )

        AboutSection(title = stringResource(R.string.about_us)) {
            Text(
                text = stringResource(info.aboutUs),
                style = MaterialTheme.typography.bodyLarge,
                color = colors.onSurface
            )
        }

        AboutSection(title = stringResource(R.string.about_goals_title)) {
            OutlinedInfoCard {
                info.goals.forEach { goal ->
                    IconTextRow(icon = goal.icon, text = stringResource(goal.text))
                }
            }
        }

        AboutSection(title = stringResource(R.string.contact_us)) {
            OutlinedInfoCard {
                IconTextRow(
                    icon = R.drawable.location,
                    text = stringResource(info.address)
                )
                IconTextRow(icon = R.drawable.phone, text = info.phone)
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    OutlinedButton(
                        onClick = onCallClick,
                        interactionSource = interaction,
                        modifier = Modifier
                            .weight(1f)
                            .pressScale(interaction),
                    ) { Text(stringResource(R.string.call_us)) }
                    Button(
                        onClick = onWhatsAppClick,
                        interactionSource = interaction,
                        modifier = Modifier
                            .weight(1f)
                            .pressScale(interaction)
                    ) { Text(stringResource(R.string.whatsapp)) }
                }
            }
        }
    }
}

@Preview(showSystemUi = true, locale = "ar")
@Composable
private fun AboutScreenPreview() {
    TawasolTheme {
        AboutScreen(info = aboutInfo, onBackClick = {}, onCallClick = {}, onWhatsAppClick = {})
    }
}