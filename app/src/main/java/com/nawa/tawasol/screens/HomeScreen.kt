package com.nawa.tawasol.screens

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.R
import com.nawa.tawasol.components.CategoryGrid
import com.nawa.tawasol.components.DayBanner
import com.nawa.tawasol.components.FeaturedProjectCard
import com.nawa.tawasol.components.HomeHeader
import com.nawa.tawasol.components.ImpactStatCard
import com.nawa.tawasol.components.OrganizationInfoCard
import com.nawa.tawasol.components.SectionTitle
import com.nawa.tawasol.data.FEATURED_DEFAULT_AMOUNT
import com.nawa.tawasol.data.Project
import com.nawa.tawasol.data.ProjectType
import com.nawa.tawasol.data.categories
import com.nawa.tawasol.data.impactStats
import com.nawa.tawasol.ui.theme.TawasolTheme
import java.time.LocalDate
import java.time.format.TextStyle
import java.util.Locale


@Composable
fun HomeScreen(
    project: Project,
    modifier: Modifier = Modifier,
) {
    val arabicLocale = Locale.forLanguageTag("ar")
    val currentDay = remember {
        LocalDate.now()
            .dayOfWeek
            .getDisplayName(TextStyle.FULL, arabicLocale)
    }
    var selectedAmount by rememberSaveable { mutableIntStateOf(FEATURED_DEFAULT_AMOUNT) }
    var selectedCategoryId by rememberSaveable { mutableStateOf<Int?>(null) }
    Box(
        modifier = modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp, vertical = 20.dp)

    ) {
        Column(
            modifier = modifier.verticalScroll(rememberScrollState())
        ) {
            HomeHeader(
                onNotificationClick = {},
            )
            Spacer(modifier = Modifier.height(16.dp))
            DayBanner(
                currentDay = currentDay,
                onDonateClick = {},
            )
            Spacer(modifier = Modifier.height(16.dp))
            FeaturedProjectCard(
                project = project,
                selectedAmount = selectedAmount,
                onAmountSelected = { selectedAmount = it },
                onDonateClick = {},

                )
            Spacer(Modifier.height(8.dp))
            Column(
                modifier = Modifier,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                SectionTitle(text = stringResource(R.string.choose_category))
                CategoryGrid(
                    categories = categories,
                    selectedId = selectedCategoryId,
                    onCategoryClick = { selectedCategoryId = it.id }
                )
            }

            Column(
                modifier = Modifier,
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SectionTitle(text = stringResource(R.string.our_impact))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    impactStats.forEach { stat ->
                        ImpactStatCard(stat = stat, modifier = Modifier.weight(1f))
                    }
                }
            }
            Spacer(Modifier.height(8.dp))

            OrganizationInfoCard(
                onContactClick = {},
                modifier = Modifier
            )

            Spacer(Modifier.height(8.dp))
        }
    }

}

@Preview(showSystemUi = true, locale = "ar")
@Composable
private fun HomeScreenPreview() {
    TawasolTheme {
        HomeScreen(
            project = Project(
                id = 4,
                badge = R.string.goal,
                title = R.string.full_charity_hospital,
                description = R.string.full_charity_hospital_description,
                type = ProjectType.FundingGoal,
                raised = 2000,
                goal = 50000
            ),
        )
    }

}

@Preview(
    showSystemUi = true, locale = "ar",
    uiMode = Configuration.UI_MODE_NIGHT_YES or Configuration.UI_MODE_TYPE_NORMAL,
    showBackground = true
)
@Composable
private fun HomeScreenNightPreview() {
    TawasolTheme {
        HomeScreen(
            project = Project(
                id = 4,
                badge = R.string.goal,
                title = R.string.full_charity_hospital,
                description = R.string.full_charity_hospital_description,
                type = ProjectType.FundingGoal,
                raised = 2000,
                goal = 50000
            ),
        )
    }

}