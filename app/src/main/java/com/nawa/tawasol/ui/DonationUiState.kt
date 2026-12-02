package com.nawa.tawasol.ui

import androidx.annotation.StringRes
import com.nawa.tawasol.R

enum class PaymentMethod(@StringRes val label: Int) {
    VODAFONE_CASH(R.string.payment_vodafone_cash),
    WE_CASH(R.string.payment_we_cash),
    INSTA_PAY(R.string.payment_insta_pay),
}

data class DonationUiState(
    val isMonthly: Boolean = false,
    val selectedAmount: Int = 50,
    val customAmount: String = "",
    val isAnonymous: Boolean = false,
    val selectedMethod: PaymentMethod = PaymentMethod.VODAFONE_CASH,
)