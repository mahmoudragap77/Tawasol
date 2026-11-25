package com.nawa.tawasol.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.nawa.tawasol.ui.theme.TawasolTheme

@Composable
fun InfoSection(text: String, description: String = "", modifier: Modifier = Modifier) {

    Column(
        modifier = modifier.fillMaxWidth(),
    ) {
        SectionTitle(
            text = text
        )

        SectionDescription(
            text = description
        )

    }
}

@Preview(locale = "ar", showSystemUi = true)
@Composable
private fun InfoSectionPreview() {
    TawasolTheme {
        InfoSection(
            text = "عن الكفالة ",
            description = "كفالة مادية ومعنوية للأيتام. نتابع حالة كل يتيم ونوصّل المبلغ لأسرته كل شهر"
        )
    }
}