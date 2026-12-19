package com.nawa.tawasol.components

import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nawa.tawasol.R
import com.nawa.tawasol.data.WALLET_NUMBER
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

    var initialized by rememberSaveable { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        if (!initialized) {
            viewModel.onAmountSelected(initialAmount)
            initialized = true
        }
    }

    val context = LocalContext.current
    val copiedMessage = stringResource(R.string.number_copied)
    val pickReceipt = rememberLauncherForActivityResult(
        ActivityResultContracts.PickVisualMedia()
    ) { uri -> viewModel.onReceiptPicked(uri) }

    DonationSheet(
        projectName = projectName,
        state = state,
        onDismiss = {
            viewModel.onSheetClosed()
            onDismiss()
        },
        onTypeChange = viewModel::onTypeChange,
        onAmountSelected = viewModel::onAmountSelected,
        onCustomAmountChange = viewModel::onCustomAmountChange,
        onAnonymousChange = viewModel::onAnonymousChange,
        onMethodSelected = viewModel::onMethodSelected,
        onCopyNumberClick = {
            context.copyToClipboard("wallet", WALLET_NUMBER, copiedMessage)
        },
        onPickReceiptClick = {
            pickReceipt.launch(
                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
            )
        },
        onRemoveReceiptClick = viewModel::onReceiptRemoved,
        onSendReceiptClick = viewModel::onSendReceipt,
        modifier = modifier
    )
}