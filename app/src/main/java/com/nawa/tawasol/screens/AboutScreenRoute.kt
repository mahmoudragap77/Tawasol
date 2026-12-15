package com.nawa.tawasol.screens

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.core.net.toUri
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

private fun Context.dial(phone: String) {
    if (phone.isBlank()) return
    safeStart(Intent(Intent.ACTION_DIAL, "tel:$phone".toUri()))
}

private fun Context.openWhatsApp(number: String) {
    if (number.isBlank()) return
    safeStart(Intent(Intent.ACTION_VIEW, "https://wa.me/$number".toUri()))
}

private fun Context.safeStart(intent: Intent) {
    try {
        startActivity(intent)
    } catch (_: ActivityNotFoundException) {
        // no app can handle it; nothing to do
    }
}