package com.nawa.tawasol.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nawa.tawasol.R
import com.nawa.tawasol.data.ProjectType

@Composable
fun ProjectPaymentCard(
    selectedAmount: Int,
    onAmountSelected: (Int) -> Unit,
    category: ProjectType,
    badge: Int,
    title: String,
    description: String ="",
    modifier: Modifier = Modifier,
    amounts :List<Int>
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .clip(RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp))
            .background(MaterialTheme.colorScheme.background)
            .padding(20.dp)
    ) {
        val (container ,content ) = badgeColor(category)

       Column() {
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
                       text = stringResource( badge),
                       style = MaterialTheme.typography.labelMedium.copy(
                           fontWeight = FontWeight.Bold,
                           color = content
                       ),
                   )
               }


               Text(
                   text = title,
                   style = MaterialTheme.typography.titleLarge.copy(
                       fontWeight = FontWeight.Bold,
                       color = MaterialTheme.colorScheme.onSurface,
                       fontSize = 22.sp
                   ),
                   overflow = TextOverflow.Ellipsis,
                   maxLines = 1
               )

               Spacer(modifier = Modifier.height(2.dp))

               Text(
                   text = description,
                   style = MaterialTheme.typography.titleLarge.copy(
                       color = MaterialTheme.colorScheme.onSurfaceVariant
                   )
                   ,
                   overflow = TextOverflow.Ellipsis,
                   maxLines = 1
               )
           }
           Box(
               modifier = Modifier.fillMaxWidth()
                   .clip(RoundedCornerShape(16.dp))
                   .height(170.dp)
                   .background(MaterialTheme.colorScheme.primaryContainer)
                   .padding(8.dp)

           ){
               Column(
                    modifier =Modifier.fillMaxSize()
               ) {

                   Text(
                       text = "اختر مبلغ الكفالة الشهري",
                       style = MaterialTheme.typography.titleLarge.copy(
                           fontWeight = FontWeight.Bold,
                           color = MaterialTheme.colorScheme.onSurface,
                           fontSize = 22.sp
                       ),
                       overflow = TextOverflow.Ellipsis,
                       maxLines = 1
                   )

                   Spacer(modifier = Modifier.height(2.dp))

                   Text(
                       text = description,
                       style = MaterialTheme.typography.titleLarge.copy(
                           color = MaterialTheme.colorScheme.onSurfaceVariant
                       )
                       ,
                       overflow = TextOverflow.Ellipsis,
                       maxLines = 1
                   )
                   Spacer(modifier = Modifier.height(2.dp))
                   Row(
                       modifier = Modifier
                           .fillMaxWidth()
                           .selectableGroup(),
                       horizontalArrangement = Arrangement.spacedBy(8.dp)
                   ) {
                       amounts.forEach { amount ->
                           AmountChipSheet(
                               amount = amount,
                               selected = amount == selectedAmount,
                               onClick = { onAmountSelected(amount) },
                               modifier = Modifier.weight(1f)
                           )
                       }
                   }
                   Text(
                       text = "المبالغ بالجنيه المصري (ج.م) شهريا",
                       style = MaterialTheme.typography.titleSmall.copy(
                           color = MaterialTheme.colorScheme.onSurfaceVariant
                       )
                       ,
                       overflow = TextOverflow.Ellipsis,
                       maxLines = 1
                   )

               }

           }
       }
    }
}

@Preview(showSystemUi = true, locale = "ar")
@Composable
private fun ProjectPaymentCardPreview() {
    ProjectPaymentCard(

        100,
        {},
        amounts = listOf(100, 200, 300, 500),
        category = ProjectType.Monthly,
        badge = R.string.season,
        title = stringResource(R.string.orphan_kafala),
        description = stringResource(R.string.kafala_description),
    )
}