package com.nawa.tawasol.ui.donationscreen

import androidx.annotation.StringRes
import com.nawa.tawasol.R
import com.nawa.tawasol.data.Donation
import com.nawa.tawasol.data.MonthlySponsorship


data class MyDonationsUiState(
    val donations: List<Donation> = emptyList(),
    val activeSponsorship: MonthlySponsorship? = null,
    val selectedFilter: ListFilters = ListFilters.ALL
) {
    val totalAmount: Int
        get() = donations.sumOf { it.amount }

    val donationCount: Int
        get() = donations.size

    val projectCount: Int
        get() = donations.map { it.projectId }.distinct().size

    val visibleDonations: List<Donation>
        get() = when (selectedFilter) {
            ListFilters.ALL -> donations
            ListFilters.RECEIPTS -> donations.filter { it.receiptNumber != null }
            ListFilters.UPDATES -> donations.filter { it.update != null }
        }
}

enum class ListFilters(@StringRes val label: Int) {
    ALL(R.string.filter_all),
    RECEIPTS(R.string.filter_receipts),
    UPDATES(R.string.filter_updates),
}
