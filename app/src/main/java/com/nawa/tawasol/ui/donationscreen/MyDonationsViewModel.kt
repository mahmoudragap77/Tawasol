package com.nawa.tawasol.ui.donationscreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nawa.tawasol.repository.DonationsRepository
import com.nawa.tawasol.repository.FakeDonationsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MyDonationsViewModel(
    val repository: DonationsRepository = FakeDonationsRepository()
) : ViewModel() {

    private val _uiDonationState = MutableStateFlow(MyDonationsUiState())
    val uiDonationState = _uiDonationState.asStateFlow()

    init {

        viewModelScope.launch {
            repository.getDonation().collect { list ->
                _uiDonationState.update { it.copy(donations = list) }
            }
        }
        viewModelScope.launch {
            repository.getActiveSponsorShip().collect { sponsorship ->
                _uiDonationState.update { it.copy(activeSponsorship = sponsorship) }
            }
        }

    }

    fun onFilterSelected(filter: ListFilters) {
        _uiDonationState.update { it.copy(selectedFilter = filter) }
    }
}