package com.nawa.tawasol.ui.donationscreen

import androidx.annotation.StringRes
import com.nawa.tawasol.R
import com.nawa.tawasol.data.Donation
import com.nawa.tawasol.data.MonthlySponsorship


data class MyDonationsUiState(
    val donations: List<Donation> = emptyList(),
    val activeSponsorship: MonthlySponsorship? = null,
    val selectedFilter: DonationFilter = DonationFilter.ALL,
    val isLoading: Boolean = true,
    val isError: Boolean = false,
) {
    val totalAmount: Int
        get() = donations.sumOf { it.amount }

    val donationCount: Int
        get() = donations.size

    val projectCount: Int
        get() = donations.map { it.projectId }.distinct().size

    val visibleDonations: List<Donation>
        get() = when (selectedFilter) {
            DonationFilter.ALL -> donations
            DonationFilter.RECEIPTS -> donations.filter { it.receiptNumber != null }
            DonationFilter.UPDATES -> donations.filter { it.update != null }
        }
}

enum class DonationFilter(@StringRes val label: Int) {
    ALL(R.string.filter_all),
    RECEIPTS(R.string.filter_receipts),
    UPDATES(R.string.filter_updates),
}
