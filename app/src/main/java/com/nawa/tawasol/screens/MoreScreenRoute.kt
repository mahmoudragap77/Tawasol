package com.nawa.tawasol.screens

import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext

@Composable
fun MoreScreenRoute(
    onAboutClick: () -> Unit,
    onNotificationsClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val versionName = remember { context.appVersionName() }

    MoreScreen(
        versionName = versionName,
        onLoginClick = { /* TODO: auth (Firebase) */ },
        onAboutClick = onAboutClick,
        onNotificationsClick = onNotificationsClick,
        onLanguageClick = { /* TODO: language switch after release */ },
        onContactClick = { /* TODO: contact options */ },
        onPrivacyClick = { /* TODO: privacy policy */ },
        onDeleteAccountClick = { /* TODO: delete account after auth */ },
        modifier = modifier,
    )
}

private fun Context.appVersionName(): String {
    val info = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        packageManager.getPackageInfo(packageName, PackageManager.PackageInfoFlags.of(0))
    } else {
        @Suppress("DEPRECATION")
        packageManager.getPackageInfo(packageName, 0)
    }
    return info.versionName.orEmpty()
}