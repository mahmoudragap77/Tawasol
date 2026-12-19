package com.nawa.tawasol.ui.donationscreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nawa.tawasol.repository.DonationsRepository
import com.nawa.tawasol.repository.FakeDonationsRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class MyDonationsViewModel(
    private val repository: DonationsRepository = FakeDonationsRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(MyDonationsUiState())
    val uiState = _uiState.asStateFlow()

    private var loadJob: Job? = null

    init {
        load()
    }

    fun onFilterSelected(filter: DonationFilter) {
        _uiState.update { it.copy(selectedFilter = filter) }
    }

    fun onRetry() = load()

    private fun load() {
        loadJob?.cancel()
        loadJob = viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, isError = false) }
            repository.getDonations()
                .catch { _uiState.update { s -> s.copy(isLoading = false, isError = true) } }
                .collect { list ->
                    _uiState.update { it.copy(donations = list, isLoading = false) }
                }
        }
        viewModelScope.launch {
            repository.getActiveSponsorship().collect { sponsorship ->
                _uiState.update { it.copy(activeSponsorship = sponsorship) }
            }
        }
    }
}