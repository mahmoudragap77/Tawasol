package com.nawa.tawasol.components

import androidx.compose.foundation.background
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.R
import com.nawa.tawasol.ui.ReceiptStatus
import com.nawa.tawasol.ui.theme.TawasolTheme

@Composable
fun SendReceiptSection(
    status: ReceiptStatus,
    enabled: Boolean,
    sentSummary: String,
    onPickClick: () -> Unit,
    onRemoveClick: () -> Unit,
    onSendClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme

    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        when (status) {
            ReceiptStatus.Idle -> ReceiptButton(
                text = stringResource(R.string.send_receipt),
                onClick = onPickClick,
                icon = R.drawable.upload,
                enabled = enabled
            )

            ReceiptStatus.Picked -> {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        painter = painterResource(R.drawable.check),
                        contentDescription = null,
                        tint = colors.primary,
                        modifier = Modifier.size(20.dp)
                    )
                    Text(
                        text = stringResource(R.string.receipt_picked),
                        style = MaterialTheme.typography.bodyMedium,
                        color = colors.onSurface,
                        modifier = Modifier.weight(1f)
                    )
                    TextButton(onClick = onPickClick) {
                        Text(stringResource(R.string.receipt_change))
                    }
                    TextButton(onClick = onRemoveClick) {
                        Text(stringResource(R.string.receipt_remove))
                    }
                }
                ReceiptButton(
                    text = stringResource(R.string.receipt_send_now),
                    onClick = onSendClick,
                    icon = R.drawable.upload,
                    enabled = enabled
                )
            }

            ReceiptStatus.Uploading -> ReceiptButton(
                text = stringResource(R.string.receipt_sending),
                onClick = {},
                enabled = false,
                loading = true,
            )

            ReceiptStatus.Sent -> ReceiptSentCard(sentSummary)
        }

        if (status != ReceiptStatus.Sent) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.shield_check),
                    contentDescription = null,
                    tint = colors.onSurfaceVariant,
                    modifier = Modifier.size(16.dp)
                )
                Text(
                    text = stringResource(R.string.donation_receipt_note),
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
private fun ReceiptButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: Int? = null,
    enabled: Boolean = true,
    loading: Boolean = false,
) {
    val interaction = remember { MutableInteractionSource() }
    Button(
        onClick = onClick,
        enabled = enabled,
        interactionSource = interaction,
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .pressScale(interaction),
        shape = RoundedCornerShape(28.dp)
    ) {
        if (loading) {
            CircularProgressIndicator(
                modifier = Modifier.size(20.dp),
                strokeWidth = 2.dp,
            )
        } else if (icon != null) {
            Icon(
                painter = painterResource(icon),
                contentDescription = null,
                modifier = Modifier.size(20.dp)
            )
        }
        Spacer(Modifier.width(8.dp))
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
private fun ReceiptSentCard(summary: String, modifier: Modifier = Modifier) {
    val colors = MaterialTheme.colorScheme
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .background(colors.primaryContainer)
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            painter = painterResource(R.drawable.check),
            contentDescription = null,
            tint = colors.onPrimaryContainer,
            modifier = Modifier.size(32.dp)
        )
        Text(
            text = stringResource(R.string.receipt_sent_title),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold,
            color = colors.onPrimaryContainer
        )
        Text(
            text = summary,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            color = colors.onPrimaryContainer
        )
        Text(
            text = stringResource(R.string.receipt_sent_body),
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            color = colors.onPrimaryContainer
        )
    }
}

@Preview(showBackground = true, locale = "ar")
@Composable
private fun ReceiptIdlePreview() = TawasolTheme {
    SendReceiptSection(
        ReceiptStatus.Sent, true,
        "تبرع بقيمة 100 ج.م عبر فودافون كاش",
        {},
        {},
        {}
    )
}


@Preview(showBackground = true, locale = "ar")
@Composable
private fun ReceiptPickedPreview() = TawasolTheme {
    SendReceiptSection(
        ReceiptStatus.Idle, true,
        "تبرع بقيمة 100 ج.م عبر فودافون كاش",
        {},
        {},
        {}
    )
}

@Preview(showBackground = true, locale = "ar")
@Composable
private fun ReceiptSentPreview() = TawasolTheme {
    SendReceiptSection(
        ReceiptStatus.Picked, true,
        "تبرع بقيمة 100 ج.م عبر فودافون كاش",
        {},
        {},
        {}
    )
}