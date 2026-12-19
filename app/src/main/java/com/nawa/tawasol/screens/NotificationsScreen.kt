package com.nawa.tawasol.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.R
import com.nawa.tawasol.components.EmptyView
import com.nawa.tawasol.components.NotificationItem
import com.nawa.tawasol.components.ScreenHeader
import com.nawa.tawasol.data.AppNotification
import com.nawa.tawasol.data.notifications
import com.nawa.tawasol.ui.theme.TawasolTheme

@Composable
fun NotificationsScreen(
    notifications: List<AppNotification>,
    onBackClick: () -> Unit,
    onNotificationClick: (AppNotification) -> Unit,
    modifier: Modifier = Modifier,
) {
    val (today, older) = remember(notifications) { notifications.partition { it.isToday } }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .navigationBarsPadding()
            .padding(top = 20.dp, start = 20.dp, end = 20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        ScreenHeader(
            title = stringResource(R.string.more_notifications),
            onBackClick = onBackClick,
        )

        if (notifications.isEmpty()) {
            EmptyView(
                message = stringResource(R.string.notifications_empty),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth(),
                icon = R.drawable.bell,
            )
        } else {
            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 20.dp),
            ) {
                if (today.isNotEmpty()) {
                    item(key = "header_today") {
                        SectionLabel(stringResource(R.string.notifications_today))
                    }
                    items(today, key = { it.id }) { item ->
                        NotificationItem(item, onClick = { onNotificationClick(item) })
                    }
                }
                if (older.isNotEmpty()) {
                    item(key = "header_older") {
                        SectionLabel(stringResource(R.string.notifications_older))
                    }
                    items(older, key = { it.id }) { item ->
                        NotificationItem(item, onClick = { onNotificationClick(item) })
                    }
                }
            }
        }
    }
}

@Composable
private fun SectionLabel(text: String, modifier: Modifier = Modifier) {
    Text(
        text = text,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        modifier = modifier,
    )
}

@Preview(showSystemUi = true, locale = "ar")
@Composable
private fun NotificationsScreenPreview() {
    TawasolTheme {
        NotificationsScreen(
            notifications = notifications,
            onBackClick = {},
            onNotificationClick = {},
        )
    }
}

@Preview(showSystemUi = true, locale = "ar")
@Composable
private fun NotificationsScreenEmptyPreview() {
    TawasolTheme {
        NotificationsScreen(
            notifications = emptyList(),
            onBackClick = {},
            onNotificationClick = {},
        )
    }
}
