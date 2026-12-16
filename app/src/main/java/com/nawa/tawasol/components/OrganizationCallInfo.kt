package com.nawa.tawasol.components

import android.content.Context
import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.core.net.toUri
import com.nawa.tawasol.data.aboutInfo


@Composable
fun OrganizationCallInfo() {
    val context = LocalContext.current

    OrganizationInfoCard(
        onContactClick = {
            context.openContactChooser(
                phone = aboutInfo.phone,
                whatsappNumber = aboutInfo.whatsApp
            )
        }
    )
}

private fun Context.openContactChooser(
    phone: String,
    whatsappNumber: String
) {
    // Call Intent
    val callIntent = Intent(
        Intent.ACTION_DIAL,
        "tel:$phone".toUri()
    )

    // WhatsApp Intent
    val whatsappIntent = Intent(
        Intent.ACTION_VIEW,
        "https://wa.me/$whatsappNumber".toUri()
    )

    val chooser = Intent.createChooser(
        whatsappIntent,
        "How would you like to connect?"
    ).apply {
        putExtra(
            Intent.EXTRA_INITIAL_INTENTS,
            arrayOf(callIntent)
        )
    }

    startActivity(chooser)
}
