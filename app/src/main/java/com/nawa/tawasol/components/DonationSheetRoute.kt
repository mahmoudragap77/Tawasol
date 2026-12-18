package com.nawa.tawasol.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nawa.tawasol.ui.DonationViewModel

@Composable
fun DonationSheetRoute(
    projectName: String,
    onDismiss: () -> Unit,
    initialAmount: Int,
    modifier: Modifier = Modifier,
    viewModel: DonationViewModel = hiltViewModel(),
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    var initialized by rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        if (!initialized) {
            viewModel.onAmountSelected(initialAmount)
            initialized = true
        }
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