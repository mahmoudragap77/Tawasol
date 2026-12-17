package com.nawa.tawasol.components

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import androidx.core.net.toUri

fun Context.dial(phone: String) {
    if (phone.isBlank()) return
    safeStart(Intent(Intent.ACTION_DIAL, "tel:$phone".toUri()))
}

fun Context.openWhatsApp(number: String) {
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