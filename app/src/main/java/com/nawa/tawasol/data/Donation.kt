package com.nawa.tawasol.data

import androidx.annotation.StringRes
import com.nawa.tawasol.R

enum class PaymentMethod(@StringRes val label: Int) {
    VODAFONE_CASH(R.string.payment_vodafone_cash),
    WE_CASH(R.string.payment_we_cash),
    INSTA_PAY(R.string.payment_insta_pay),
}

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

enum class DonationStatus(@StringRes val label: Int) {
    CONFIRMED(R.string.donation_status_confirmed),
    PENDING(R.string.donation_status_pending)
}
