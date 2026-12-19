package com.nawa.tawasol.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.nawa.tawasol.data.notifications

@Composable
fun NotificationsScreenRoute(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    NotificationsScreen(
        notifications = notifications,
        onBackClick = onBackClick,
        onNotificationClick = { /* TODO: mark as read / open details (Firebase) */ },
        modifier = modifier,
    )
}
