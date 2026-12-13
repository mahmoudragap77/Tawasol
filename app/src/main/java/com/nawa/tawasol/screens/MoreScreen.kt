package com.nawa.tawasol.screens


import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.R
import com.nawa.tawasol.components.GuestCard
import com.nawa.tawasol.components.SettingsRow
import com.nawa.tawasol.ui.theme.TawasolTheme

@Composable
fun MoreScreen(
    versionName: String,
    onLoginClick: () -> Unit,
    onAboutClick: () -> Unit,
    onNotificationsClick: () -> Unit,
    onLanguageClick: () -> Unit,
    onContactClick: () -> Unit,
    onPrivacyClick: () -> Unit,
    onDeleteAccountClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        Text(
            text = stringResource(R.string.more),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = colors.onBackground,
        )

        GuestCard(onLoginClick = onLoginClick)

        MoreCard {
            SettingsRow(
                icon = R.drawable.info,
                title = stringResource(R.string.more_about),
                onClick = onAboutClick,
            )
            MoreDivider()
            SettingsRow(
                icon = R.drawable.bell,
                title = stringResource(R.string.more_notifications),
                onClick = onNotificationsClick,
            )
            MoreDivider()
            SettingsRow(
                icon = R.drawable.globe,
                title = stringResource(R.string.more_language),
                onClick = onLanguageClick,
                trailing = {
                    Text(
                        text = stringResource(R.string.more_language_value),
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.onSurfaceVariant,
                    )
                },
            )
            MoreDivider()
            SettingsRow(
                icon = R.drawable.phone,
                title = stringResource(R.string.contact_us),
                onClick = onContactClick,
            )
            MoreDivider()
            SettingsRow(
                icon = R.drawable.shield,
                title = stringResource(R.string.more_privacy),
                onClick = onPrivacyClick,
            )
        }

        MoreCard {
            SettingsRow(
                icon = R.drawable.trash,
                title = stringResource(R.string.more_delete_account),
                onClick = onDeleteAccountClick,
                contentColor = colors.error,
                trailing = null,
            )
        }

        Text(
            text = stringResource(R.string.more_version, versionName),
            style = MaterialTheme.typography.bodySmall,
            color = colors.onSurfaceVariant,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
private fun MoreCard(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
        Column(content = content)
    }
}

@Composable
private fun MoreDivider() {
    HorizontalDivider(
        modifier = Modifier.padding(horizontal = 16.dp),
        color = MaterialTheme.colorScheme.outlineVariant,
    )
}

@Preview(showSystemUi = true, showBackground = true, locale = "ar")
@Composable
private fun MoreScreenPreview() {
    TawasolTheme {
        MoreScreen(
            versionName = "1.0",
            onLoginClick = {}, onAboutClick = {}, onNotificationsClick = {},
            onLanguageClick = {}, onContactClick = {}, onPrivacyClick = {},
            onDeleteAccountClick = {},
        )
    }
}

@Preview(
    showSystemUi = true, showBackground = true, locale = "ar",
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
private fun MoreScreenDarkPreview() {
    TawasolTheme {
        MoreScreen(
            versionName = "1.0",
            onLoginClick = {}, onAboutClick = {}, onNotificationsClick = {},
            onLanguageClick = {}, onContactClick = {}, onPrivacyClick = {},
            onDeleteAccountClick = {},
        )
    }
}