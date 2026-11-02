package com.nawa.tawasol.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.nawa.tawasol.R
import com.nawa.tawasol.data.Project
import com.nawa.tawasol.data.ProjectType
import com.nawa.tawasol.screens.DonateScreen
import com.nawa.tawasol.screens.HomeScreen
import com.nawa.tawasol.screens.ProjectDetailsScreen
import com.nawa.tawasol.screens.ProjectsScreen

data class Tab(val key: NavKey, val label: String, val icon: Painter)
@Composable
fun AppNav(modifier: Modifier = Modifier) {
    val projects = listOf(
        Project(
            id = 0,
            badge = R.string.monthly,
            title = R.string.orphan_kafala,
            description = R.string.kafala_description,
            type = ProjectType.Monthly,
        ),
        Project(
            id = 1,
            badge = R.string.monthly,
            title = R.string.food_bag,
            description = R.string.food_bag_Description,
            type = ProjectType.Monthly,
        ),
        Project(
            id = 2,
            badge = R.string.season,
            title = R.string.winter_blanket,
            description = R.string.winter_blanket_description,
            type = ProjectType.Seasonal,
        ),
        Project(
            id = 3,
            badge = R.string.monthly,
            title = R.string.patient_card,
            description = R.string.patient_card_description,
            type = ProjectType.Monthly,
        ),
        Project(
            id = 4,
            badge = R.string.gaol,
            title = R.string.full_charity_hospital,
            description = R.string.full_charity_hospital_description,
            type = ProjectType.FundingGoal,
        ),
    )


    val tabs = listOf(
        Tab(HomeKey, stringResource(R.string.home), icon = painterResource(id = R.drawable.home)),
        Tab(ProjectsKey,
            stringResource(R.string.projects), icon = painterResource(id = R.drawable.grid)),
        Tab(DonateKey, stringResource(R.string.donate), icon = painterResource(R.drawable.heart)),
    )
    val backStack = rememberNavBackStack(HomeKey)
    var selectedTab by rememberSaveable { mutableStateOf(0) }

    Scaffold(
        modifier = Modifier,
        bottomBar = {
            NavigationBar {
                tabs.forEachIndexed { index, tab ->
                    NavigationBarItem(
                        selected = selectedTab == index,
                        onClick = {
                            selectedTab = index
                            backStack.clear()
                            backStack.add(tab.key)
                        },
                        icon = {
                            Icon(painter = tab.icon, contentDescription = tab.label)
                        },
                        label = {
                            Text(text = tab.label)
                        }
                    )
                }
            }
        }
    )
    { innerPadding ->
        NavDisplay(
            backStack = backStack,
            modifier = modifier.padding(innerPadding),
            entryProvider = entryProvider {
                entry<HomeKey> { HomeScreen() }
                entry<DonateKey> { DonateScreen() }
                entry<ProjectsKey> { ProjectsScreen(projectList = projects, onClick = { backStack.add(ProjectDetailKey(it)) }) }
                entry<ProjectDetailKey> {key-> ProjectDetailsScreen(itemId = key.id, projects = projects) }
            }
        )
    }
}