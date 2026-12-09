package com.nawa.tawasol.ui

import androidx.lifecycle.ViewModel
import com.nawa.tawasol.data.PaymentMethod
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update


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
}