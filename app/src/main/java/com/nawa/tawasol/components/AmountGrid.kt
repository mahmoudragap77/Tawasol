package com.nawa.tawasol.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.R
import com.nawa.tawasol.data.donationAmounts
import com.nawa.tawasol.ui.theme.TawasolTheme

@Composable
fun AmountGrid(
    selectedAmount: Int,
    customAmount: String,
    onAmountSelected: (Int) -> Unit,
    onCustomAmountChange: (String) -> Unit,
    modifier: Modifier = Modifier,
    amounts: List<Int> = donationAmounts,
    columns: Int = 3,
) {
    val rows = amounts.chunked(columns)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .selectableGroup(),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        rows.forEachIndexed { index, rowItems ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                rowItems.forEach { amount ->
                    AmountChip(
                        amount = amount,
                        selected = customAmount.isEmpty() && amount == selectedAmount,
                        onClick = { onAmountSelected(amount) },
                        modifier = Modifier.weight(1f)
                    )
                }

                if (index == rows.lastIndex) {
                    CustomAmountField(
                        value = customAmount,
                        onValueChange = onCustomAmountChange,
                        modifier = Modifier.weight(1f)
                    )
                    repeat(columns - rowItems.size - 1) {
                        Spacer(Modifier.weight(1f))
                    }
                }
            }
        }
    }
}

@Composable
private fun CustomAmountField(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    OutlinedTextField(
        value = value,
        onValueChange = { onValueChange(it.filter(Char::isDigit)) },
        placeholder = {
            Text(
                text = stringResource(R.string.other_amount),
                style = MaterialTheme.typography.labelMedium
            )
        },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        shape = RoundedCornerShape(14.dp),
        modifier = modifier
    )
}

@Preview(showSystemUi = true, locale = "ar")
@Composable
private fun AmountGridPreview() {
    TawasolTheme {
        var selected by remember { mutableIntStateOf(50) }
        var custom by remember { mutableStateOf("") }
        AmountGrid(
            selectedAmount = selected,
            customAmount = custom,
            onAmountSelected = {
                selected = it
                custom = ""
            },
            onCustomAmountChange = { custom = it },
            modifier = Modifier.padding(20.dp)
        )
    }
}