package com.nawa.tawasol.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.R
import com.nawa.tawasol.data.PaymentMethod
import com.nawa.tawasol.data.WALLET_NUMBER
import com.nawa.tawasol.ui.DonationUiState
import com.nawa.tawasol.ui.theme.TawasolTheme

@Composable
fun DonationSheetContent(
    projectName: String,
    state: DonationUiState,
    onClose: () -> Unit,
    onTypeChange: (Boolean) -> Unit,
    onAmountSelected: (Int) -> Unit,
    onCustomAmountChange: (String) -> Unit,
    onAnonymousChange: (Boolean) -> Unit,
    onMethodSelected: (PaymentMethod) -> Unit,
    onCopyNumberClick: () -> Unit,
    onPickReceiptClick: () -> Unit,
    onRemoveReceiptClick: () -> Unit,
    onSendReceiptClick: () -> Unit,
    modifier: Modifier = Modifier,
) {

    val methodName = stringResource(state.selectedMethod.label)

    Column(
        modifier = modifier
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
            .padding(bottom = 24.dp)
            .navigationBarsPadding(),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = stringResource(R.string.donation_sheet_title),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = stringResource(R.string.donation_sheet_subtitle, projectName),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(onClick = onClose) {
                Icon(
                    painter = painterResource(R.drawable.close),
                    contentDescription = stringResource(R.string.close)
                )
            }
        }

        DonationTypeToggle(
            isMonthly = state.isMonthly,
            onTypeChange = onTypeChange
        )
        AmountGrid(
            selectedAmount = state.selectedAmount,
            customAmount = state.customAmount,
            onAmountSelected = onAmountSelected,
            onCustomAmountChange = onCustomAmountChange
        )
        AnonymousSwitch(
            checked = state.isAnonymous,
            onSwitchClicked = onAnonymousChange
        )

        Text(
            text = stringResource(R.string.transfer_method),
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            PaymentMethod.entries.forEach { method ->
                PaymentMethodItem(
                    method = method,
                    selected = method == state.selectedMethod,
                    onClick = { onMethodSelected(method) }
                )
            }
        }

        val methodName = stringResource(state.selectedMethod.label)

        TransferNumberCard(
            summary = stringResource(
                if (state.isMonthly) R.string.transfer_summary_monthly else R.string.transfer_summary,
                state.amount,
                methodName,
            ),
            number = WALLET_NUMBER,
            onCopyClick = onCopyNumberClick
        )
        SendReceiptSection(
            status = state.receiptStatus,
            enabled = state.canSendReceipt,
            sentSummary = stringResource(R.string.receipt_sent_summary, state.amount, methodName),
            onPickClick = onPickReceiptClick,
            onRemoveClick = onRemoveReceiptClick,
            onSendClick = onSendReceiptClick,
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DonationSheet(
    projectName: String,
    state: DonationUiState,
    onDismiss: () -> Unit,
    onTypeChange: (Boolean) -> Unit,
    onAmountSelected: (Int) -> Unit,
    onCustomAmountChange: (String) -> Unit,
    onAnonymousChange: (Boolean) -> Unit,
    onMethodSelected: (PaymentMethod) -> Unit,
    onCopyNumberClick: () -> Unit,
    onPickReceiptClick: () -> Unit,
    onRemoveReceiptClick: () -> Unit,
    onSendReceiptClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = MaterialTheme.colorScheme.surface,
        modifier = modifier
    ) {
        DonationSheetContent(
            projectName = projectName,
            state = state,
            onClose = onDismiss,
            onTypeChange = onTypeChange,
            onAmountSelected = onAmountSelected,
            onCustomAmountChange = onCustomAmountChange,
            onAnonymousChange = onAnonymousChange,
            onMethodSelected = onMethodSelected,
            onCopyNumberClick = onCopyNumberClick,
            onSendReceiptClick = onSendReceiptClick,
            onPickReceiptClick = onPickReceiptClick,
            onRemoveReceiptClick = onRemoveReceiptClick
        )
    }
}

@Preview(showSystemUi = true, showBackground = true, locale = "ar")
@Composable
private fun DonationSheetContentPreview() {
    TawasolTheme {
        DonationSheetContent(
            projectName = "بطانية الشتاء",
            state = DonationUiState(),
            onClose = {},
            onTypeChange = {},
            onAmountSelected = {},
            onCustomAmountChange = {},
            onAnonymousChange = {},
            onMethodSelected = {},
            onCopyNumberClick = {},
            onSendReceiptClick = {},
            onPickReceiptClick = {},
            onRemoveReceiptClick = {}
        )
    }
}