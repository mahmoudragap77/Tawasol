package com.nawa.tawasol.components

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.data.AppNotification
import com.nawa.tawasol.data.NotificationType
import com.nawa.tawasol.data.notifications
import com.nawa.tawasol.ui.theme.TawasolTheme
import java.time.format.DateTimeFormatter
import java.time.format.FormatStyle

@Composable
fun NotificationItem(
    notification: AppNotification,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    val interaction = remember { MutableInteractionSource() }
    val (iconBackground, iconTint) = notification.type.iconColors()

    val timeText = remember(notification) {
        if (notification.isToday) {
            notification.time.format(DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT))
        } else {
            notification.date.format(DateTimeFormatter.ofLocalizedDate(FormatStyle.MEDIUM))
        }
    }

    Surface(
        onClick = onClick,
        interactionSource = interaction,
        modifier = modifier
            .fillMaxWidth()
            .pressScale(interaction),
        shape = RoundedCornerShape(20.dp),
        color = colors.surface,
        border = BorderStroke(
            width = 1.dp,
            color = if (notification.isRead) colors.outlineVariant else colors.secondary,
        ),
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top,
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(iconBackground, CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    painter = painterResource(notification.type.icon),
                    contentDescription = null,
                    tint = iconTint,
                    modifier = Modifier.size(22.dp),
                )
            }
            Column(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                Text(
                    text = stringResource(notification.title),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = colors.onSurface,
                )
                Text(
                    text = stringResource(notification.body),
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.onSurfaceVariant,
                )
                Text(
                    text = timeText,
                    style = MaterialTheme.typography.labelSmall,
                    color = colors.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun NotificationType.iconColors(): Pair<Color, Color> {
    val colors = MaterialTheme.colorScheme
    return when (this) {
        NotificationType.DonationConfirmed -> colors.primaryContainer to colors.onPrimaryContainer
        NotificationType.FridaySadaqa -> colors.tertiaryContainer to colors.tertiary
        NotificationType.CharityUpdate,
        NotificationType.MonthlyReminder -> colors.surfaceVariant to colors.onSurfaceVariant
    }
}

@Preview(locale = "ar", showBackground = true)
@Preview(
    locale = "ar", showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
private fun NotificationItemUnreadPreview() {
    TawasolTheme {
        NotificationItem(
            notification = notifications[0],
            onClick = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}

@Preview(locale = "ar", showBackground = true)
@Composable
private fun NotificationItemReadPreview() {
    TawasolTheme {
        NotificationItem(
            notification = notifications[1],
            onClick = {},
            modifier = Modifier.padding(16.dp),
        )
    }
}
