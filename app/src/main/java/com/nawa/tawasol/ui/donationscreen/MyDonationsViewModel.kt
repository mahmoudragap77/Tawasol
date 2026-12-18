package com.nawa.tawasol.ui.donationscreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nawa.tawasol.repository.DonationsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MyDonationsViewModel @Inject constructor(
    private val repository: DonationsRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(MyDonationsUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getDonations().collect { list ->
                _uiState.update { it.copy(donations = list) }
            }
        }
        viewModelScope.launch {
            repository.getActiveSponsorship().collect { sponsorship ->
                _uiState.update { it.copy(activeSponsorship = sponsorship) }
            }
        }

    }

    fun onFilterSelected(filter: DonationFilter) {
        _uiState.update { it.copy(selectedFilter = filter) }
    }
}