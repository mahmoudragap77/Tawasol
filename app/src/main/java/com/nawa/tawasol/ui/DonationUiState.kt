package com.nawa.tawasol.ui

import android.net.Uri
import com.nawa.tawasol.data.PaymentMethod


enum class ReceiptStatus { Idle, Picked, Uploading, Sent }

data class DonationUiState(
    val isMonthly: Boolean = false,
    val selectedAmount: Int = 50,
    val customAmount: String = "",
    val isAnonymous: Boolean = false,
    val selectedMethod: PaymentMethod = PaymentMethod.VODAFONE_CASH,
    val receiptUri: Uri? = null,
    val receiptStatus: ReceiptStatus = ReceiptStatus.Idle,
) {
    val amount: Int
        get() = customAmount.toIntOrNull()?.takeIf { it > 0 } ?: selectedAmount

    val canSendReceipt: Boolean
        get() = amount > 0
}