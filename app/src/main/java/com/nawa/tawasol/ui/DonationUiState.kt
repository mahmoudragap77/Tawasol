package com.nawa.tawasol.ui

import com.nawa.tawasol.data.PaymentMethod


data class DonationUiState(
    val isMonthly: Boolean = false,
    val selectedAmount: Int = 50,
    val customAmount: String = "",
    val isAnonymous: Boolean = false,
    val selectedMethod: PaymentMethod = PaymentMethod.VODAFONE_CASH,
)