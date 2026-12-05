package com.nawa.tawasol.data

import androidx.annotation.StringRes
import com.nawa.tawasol.R
import com.nawa.tawasol.ui.PaymentMethod

data class Donation(
    val id: Int,
    val projectId: Int,
    val title: String,
    val amount: Int,
    val date: String,
    val paymentMethod: PaymentMethod,
    val receiptNumber: String?,
    val status: DonationStatus,
    val update: String? = null,
)

data class MonthlySponsorship(
    val title: String,
    val amount: Int,
    val nextDate: String
)

enum class DonationStatus(@StringRes label: Int) {
    CONFIRMED(R.string.confirm),
    PENDING(R.string.pending)
}
