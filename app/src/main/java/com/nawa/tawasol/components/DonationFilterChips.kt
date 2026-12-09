package com.nawa.tawasol.components

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.ui.donationscreen.DonationFilter
import com.nawa.tawasol.ui.theme.TawasolTheme

@Composable
fun DonationFilterChips(
    selected: DonationFilter,
    onFilterSelected: (DonationFilter) -> Unit,
    modifier: Modifier = Modifier
) {

    Row(
        modifier = modifier
            .selectableGroup(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        DonationFilter.entries.forEach { filter ->
            DonationFilterCustomChip(
                text = stringResource(filter.label),
                selected = filter == selected,
                onFilterSelected = { onFilterSelected(filter) }
            )
        }
    }


}

@Preview(locale = "ar", showSystemUi = true)
@Composable
private fun DonationFilterChipsPreview() {
    TawasolTheme {
        DonationFilterChips(
            selected = DonationFilter.ALL,
            onFilterSelected = {}
        )
    }
}

@Preview(
    showSystemUi = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL
)
@Composable
private fun DonationFilterChipsDarkPreview() {
    TawasolTheme {
        DonationFilterChips(
            selected = DonationFilter.ALL,
            onFilterSelected = {})
    }
}
