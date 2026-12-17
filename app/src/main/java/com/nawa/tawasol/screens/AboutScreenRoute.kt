package com.nawa.tawasol.screens

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.nawa.tawasol.components.dial
import com.nawa.tawasol.components.openWhatsApp
import com.nawa.tawasol.data.aboutInfo

@Composable
fun AboutScreenRoute(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current

    AboutScreen(
        info = aboutInfo,
        onBackClick = onBackClick,
        onCallClick = { context.dial(aboutInfo.phone) },
        onWhatsAppClick = { context.openWhatsApp(aboutInfo.whatsApp) },
        modifier = modifier
    )
}

