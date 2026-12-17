package com.nawa.tawasol.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.R
import com.nawa.tawasol.data.Donation
import com.nawa.tawasol.data.DonationStatus
import com.nawa.tawasol.data.PaymentMethod
import com.nawa.tawasol.ui.theme.TawasolTheme

@Composable
fun DonationCard(
    donation: Donation,
    onReceiptClick: () -> Unit,
    onDonateAgainClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme

    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        color = colors.surface,
        border = BorderStroke(1.dp, colors.outlineVariant),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            DonationHeader(donation)
            DonationStatusBadge(donation.status)

            donation.update?.let { text ->
                ProjectUpdateBox(text)
            }

            when (donation.status) {
                DonationStatus.CONFIRMED -> DonationActions(
                    onReceiptClick = onReceiptClick,
                    onDonateAgainClick = onDonateAgainClick,
                )

                DonationStatus.PENDING -> Text(
                    text = stringResource(R.string.donation_pending_note),
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun DonationHeader(donation: Donation) {
    val method = stringResource(donation.paymentMethod.label)
    val meta = if (donation.receiptNumber != null) {
        stringResource(
            R.string.donation_meta_with_receipt,
            donation.date, method, donation.receiptNumber,
        )
    } else {
        stringResource(R.string.donation_meta_pending, donation.date, method)
    }

    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,


            verticalAlignment = Alignment.CenterVertically,
        ) {
            Text(
                text = donation.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f),
            )
            Text(
                text = stringResource(R.string.donation_amount_egp, donation.amount),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
            )
        }
        Text(
            text = meta,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun ProjectUpdateBox(text: String) {
    val colors = MaterialTheme.colorScheme

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(colors.surfaceVariant)
            .padding(10.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(12.dp))
                .background(colors.outlineVariant),
        )
        Column(
            modifier = Modifier.weight(1f),
            verticalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            Text(
                text = stringResource(R.string.update_title),
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = text,
                style = MaterialTheme.typography.bodySmall,
                color = colors.onSurfaceVariant,
            )
        }
    }
}

@Composable
private fun DonationActions(
    onReceiptClick: () -> Unit,
    onDonateAgainClick: () -> Unit,
) {
    val receiptInteraction = remember { MutableInteractionSource() }
    val donateAgainInteraction = remember { MutableInteractionSource() }
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        OutlinedButton(
            onClick = onReceiptClick,
            interactionSource = receiptInteraction,
            modifier = Modifier
                .weight(1f)
                .height(48.dp)
                .pressScale(receiptInteraction),
        ) {
            Text(stringResource(R.string.receipt_pdf))
        }
        Button(
            onClick = onDonateAgainClick,
            interactionSource = donateAgainInteraction,
            modifier = Modifier
                .weight(1f)
                .height(48.dp)
                .pressScale(donateAgainInteraction),
        ) {
            Text(stringResource(R.string.donate_again))
        }
    }
}

private val confirmedSample = Donation(
    id = 1, projectId = 3, title = "بطانية الشتاء", amount = 50,
    date = "12 نوفمبر 2026", paymentMethod = PaymentMethod.VODAFONE_CASH,
    receiptNumber = "10234", status = DonationStatus.CONFIRMED,
    update = "تحديث عام من الجمعية، دون أسماء أو صور المستفيدين",
)

private val pendingSample = Donation(
    id = 2, projectId = 5, title = "زكاة المال", amount = 500,
    date = "28 نوفمبر 2026", paymentMethod = PaymentMethod.INSTA_PAY,
    receiptNumber = null, status = DonationStatus.PENDING,
)

@Preview(locale = "ar", showBackground = true)
@Composable
private fun DonationCardConfirmedPreview() {
    TawasolTheme {
        DonationCard(confirmedSample, onReceiptClick = {}, onDonateAgainClick = {})
    }
}

@Preview(locale = "ar", showBackground = true)
@Composable
private fun DonationCardPendingPreview() {
    TawasolTheme {
        DonationCard(pendingSample, onReceiptClick = {}, onDonateAgainClick = {})
    }
}