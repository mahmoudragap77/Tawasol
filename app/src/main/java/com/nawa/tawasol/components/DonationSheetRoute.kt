package com.nawa.tawasol.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nawa.tawasol.ui.DonationViewModel

@Composable
fun DonationSheetRoute(
    projectName: String,
    onDismiss: () -> Unit,
    initialAmount: Int,
    modifier: Modifier = Modifier,
    viewModel: DonationViewModel = viewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.onAmountSelected(initialAmount)
    }
    DonationSheet(
        projectName = projectName,
        state = state,
        onDismiss = onDismiss,
        onTypeChange = viewModel::onTypeChange,
        onAmountSelected = viewModel::onAmountSelected,
        onCustomAmountChange = viewModel::onCustomAmountChange,
        onAnonymousChange = viewModel::onAnonymousChange,
        onMethodSelected = viewModel::onMethodSelected,
        onCopyNumberClick = {},
        onSendReceiptClick = {},
        modifier = modifier
    )
}