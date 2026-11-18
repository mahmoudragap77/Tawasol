package com.nawa.tawasol.screens

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.nawa.tawasol.data.defaultAmounts
import com.nawa.tawasol.data.projects
import com.nawa.tawasol.ui.theme.TawasolTheme


@Composable
fun ProjectDetailsScreenRoute(
    itemId: Int,
    modifier : Modifier = Modifier
) {
    val project = remember(itemId) { projects.firstOrNull { it.id == itemId } }
    var selectedAmount by rememberSaveable { mutableIntStateOf(defaultAmounts.first()) }

    if (project != null) {
        ProjectDetailsScreenRoute(
            project = project,
            amounts = defaultAmounts,
            selectedAmount = selectedAmount,
            onAmountSelected = { selectedAmount = it},
            modifier = modifier
        )
    } else {
        Text(
            text = "Project Not found"
        )
    }


}

@Preview(showSystemUi = true, showBackground = true, locale = "ar")
@Composable
private fun ProjectDetailsScreenRoutePreview() {
    TawasolTheme() {
        ProjectDetailsScreenRoute(
            itemId = 1,

        )
    }


}