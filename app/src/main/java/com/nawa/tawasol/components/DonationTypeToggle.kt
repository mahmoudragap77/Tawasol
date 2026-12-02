package com.nawa.tawasol.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.R
import com.nawa.tawasol.ui.theme.TawasolTheme

@Composable
fun DonationTypeToggle(
    isMonthly: Boolean,
    onTypeChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
) {
    val colors = MaterialTheme.colorScheme
    val options = listOf(
        false to R.string.donation_one_time,
        true to R.string.donation_monthly,
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(colors.surfaceVariant)
            .padding(4.dp)
            .selectableGroup()
    ) {
        options.forEach { (value, label) ->
            val selected = isMonthly == value

            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(12.dp))
                    .background(if (selected) colors.surface else Color.Transparent)
                    .selectable(
                        selected = selected,
                        onClick = { onTypeChange(value) },
                        role = Role.RadioButton
                    )
                    .padding(vertical = 12.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = stringResource(label),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                    color = if (selected) colors.onSurface else colors.onSurfaceVariant
                )
            }
        }
    }
}

@Preview(showSystemUi = true, locale = "ar")
@Composable
private fun DonationTypeTogglePreview() {
    TawasolTheme {
        var isMonthly by remember { mutableStateOf(false) }
        DonationTypeToggle(
            isMonthly = isMonthly,
            onTypeChange = { isMonthly = it },
            modifier = Modifier.padding(20.dp)
        )
    }
}