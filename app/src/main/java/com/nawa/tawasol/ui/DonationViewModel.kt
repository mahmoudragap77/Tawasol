package com.nawa.tawasol.ui

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nawa.tawasol.data.PaymentMethod
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds


class DonationViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(DonationUiState())
    val uiState: StateFlow<DonationUiState> = _uiState.asStateFlow()

    fun onTypeChange(isMonthly: Boolean) {
        _uiState.update { it.copy(isMonthly = isMonthly) }
    }

    fun onAmountSelected(amount: Int) {
        _uiState.update { it.copy(selectedAmount = amount, customAmount = "") }
    }

    fun onCustomAmountChange(text: String) {
        _uiState.update {
            it.copy(
                customAmount = text.filter(Char::isDigit).take(7),
            )
        }
    }

    fun onAnonymousChange(isAnonymous: Boolean) {
        _uiState.update { it.copy(isAnonymous = isAnonymous) }
    }

    fun onMethodSelected(method: PaymentMethod) {
        _uiState.update { it.copy(selectedMethod = method) }
    }

    fun onReceiptPicked(uri: Uri?) {
        if (uri == null) return
        _uiState.update { it.copy(receiptUri = uri, receiptStatus = ReceiptStatus.Picked) }
    }

    fun onReceiptRemoved() {
        _uiState.update { it.copy(receiptUri = null, receiptStatus = ReceiptStatus.Idle) }
    }

    fun onSendReceipt() {
        if (_uiState.value.receiptStatus != ReceiptStatus.Picked) return
        viewModelScope.launch {
            _uiState.update { it.copy(receiptStatus = ReceiptStatus.Uploading) }
            delay(1_500.milliseconds) // TODO: upload to Firebase Storage
            _uiState.update { it.copy(receiptStatus = ReceiptStatus.Sent) }
        }
    }

    fun onSheetClosed() {
        if (_uiState.value.receiptStatus == ReceiptStatus.Sent) {
            _uiState.update { it.copy(receiptUri = null, receiptStatus = ReceiptStatus.Idle) }
        }
    }
}