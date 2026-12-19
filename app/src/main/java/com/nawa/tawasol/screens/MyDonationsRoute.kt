package com.nawa.tawasol.screens

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nawa.tawasol.ui.donationscreen.MyDonationsViewModel

@Composable
fun MyDonationsRoute(
    modifier: Modifier = Modifier,
    viewModel: MyDonationsViewModel = viewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    MyDonationsScreen(
        uiState = uiState,
        onFilterSelected = viewModel::onFilterSelected,
        onStopSponsorshipClick = { /* TODO: stop sponsorship */ },
        onReceiptClick = { /* TODO: open receipt PDF */ },
        onDonateAgainClick = { /* TODO: open donation sheet for this project */ },
        onRetryClick = viewModel::onRetry,
        modifier = modifier,
    )
}