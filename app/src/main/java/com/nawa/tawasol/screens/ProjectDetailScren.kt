package com.nawa.tawasol.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.R
import com.nawa.tawasol.components.AmountChip
import com.nawa.tawasol.components.DescriptionTexts
import com.nawa.tawasol.components.HeaderTexts
import com.nawa.tawasol.components.ProjectImage
import com.nawa.tawasol.components.badgeColor
import com.nawa.tawasol.data.Project
import com.nawa.tawasol.data.defaultAmounts
import com.nawa.tawasol.data.projects
import com.nawa.tawasol.ui.theme.TawasolTheme


@Composable
fun ProjectDetailsScreenRoute(
    project: Project,
    amounts: List<Int>,
    selectedAmount: Int,
    onAmountSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {


    Column(
        modifier = modifier.fillMaxSize()
    ) {
        ProjectImage(
            painter = painterResource(R.drawable.kafala),
            description = stringResource(project.title)
        )
        Box(
            modifier = modifier
                .weight(1f)
                .fillMaxWidth()
                .offset(y = (-16).dp)
                .clip(RoundedCornerShape(topStart = 20.dp, topEnd = 20.dp))
                .background(MaterialTheme.colorScheme.background)
                .padding(20.dp)
        ) {
            val (container, content) = badgeColor(project.type)

            Column {
                Column(
                    modifier = Modifier
                        .padding(start = 16.dp),
                    horizontalAlignment = Alignment.Start
                ) {
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(50))
                            .background(container)
                            .padding(horizontal = 12.dp, vertical = 4.dp)
                    ) {

                        Text(
                            text = stringResource(project.badge),
                            style = MaterialTheme.typography.labelLarge.copy(
                                fontWeight = FontWeight.ExtraBold,
                                color = content
                            ),
                        )
                    }

                    HeaderTexts(
                        text = stringResource(project.title)
                    )

                    Spacer(modifier = Modifier.height(2.dp))

                    DescriptionTexts(
                        text = stringResource(project.description)
                    )

                }
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .height(170.dp)
                        .background(MaterialTheme.colorScheme.outlineVariant)
                        .padding(8.dp)

                ) {
                    Column(
                        modifier = Modifier.fillMaxSize()
                    ) {

                        HeaderTexts(
                            text = stringResource(
                                R.string.choose_amount,
                                stringResource(project.title)
                            ),
                        )

                        Spacer(modifier = Modifier.height(2.dp))

                        DescriptionTexts(
                            text = stringResource(project.description),
                        )

                        Spacer(modifier = Modifier.height(8.dp))
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .selectableGroup(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            amounts.forEach { amount ->
                                AmountChip(
                                    amount = amount,
                                    selected = amount == selectedAmount,
                                    onClick = { onAmountSelected(amount) },
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        DescriptionTexts(
                            text = stringResource(R.string.amount_in_egp),
                            style = MaterialTheme.typography.titleSmall.copy(
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        )


                    }

                }
            }
        }

    }


}

@Preview(showSystemUi = true, showBackground = true, locale = "ar")
@Composable
private fun ProjectDetailsScreenPreview() {
    TawasolTheme {
        ProjectDetailsScreenRoute(
            project = projects.first(),
            amounts = defaultAmounts,
            selectedAmount = 500,
            onAmountSelected = { }
        )
    }


}