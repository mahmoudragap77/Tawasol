package com.nawa.tawasol.screens


import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.nawa.tawasol.components.dial
import com.nawa.tawasol.components.openWhatsApp
import com.nawa.tawasol.data.Project
import com.nawa.tawasol.data.aboutInfo

@Composable
fun HomeScreenRoute(
    project: Project,
    onCategoryClick: (Int) -> Unit,
    onNotificationClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current

    HomeScreen(
        project = project,
        onCategoryClick = onCategoryClick,
        onNotificationClick = onNotificationClick,
        onCallClick = { context.dial(aboutInfo.phone) },
        onWhatsAppClick = { context.openWhatsApp(aboutInfo.whatsApp) },
        modifier = modifier,
    )
}