package com.nawa.tawasol.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import com.nawa.tawasol.components.CustomBottomBar
import com.nawa.tawasol.data.projects
import com.nawa.tawasol.screens.DonateScreen
import com.nawa.tawasol.screens.HomeScreen
import com.nawa.tawasol.screens.MyDonationsRoute
import com.nawa.tawasol.screens.ProjectDetailsScreenRoute
import com.nawa.tawasol.screens.ProjectsScreen


@Composable
fun AppNav(modifier: Modifier = Modifier) {


    val tabs = remember {
        listOf(
            BottomTabs.Home,
            BottomTabs.Projects,
            BottomTabs.Donate,
            BottomTabs.MyDonation,
            BottomTabs.More,
        )
    }
    val backStack = rememberNavBackStack(HomeKey)
    val currentKey = backStack.lastOrNull()
    var selectedTab = tabs.firstOrNull { it.key == currentKey } ?: BottomTabs.Home
    val featuredProjectId = rememberSaveable { projects.random().id }
    val featuredProject = remember(featuredProjectId) {
        projects.first { it.id == featuredProjectId }
    }
    Scaffold(
        modifier = Modifier,
        bottomBar = {
            if (currentKey !is ProjectDetailKey) {
                CustomBottomBar(
                    tabs = tabs,
                    selectedTab = selectedTab,
                    onTabSelected = { tab ->
                        backStack.clear()
                        backStack.add(tab.key)
                    },
                )
            }

        }
    )
    { innerPadding ->
        NavDisplay(
            backStack = backStack,
            modifier = modifier.padding(innerPadding),
            entryProvider = entryProvider {
                entry<HomeKey> { HomeScreen(project = featuredProject) }
                entry<DonateKey> { DonateScreen() }
                entry<ProjectsKey> {
                    ProjectsScreen(
                        projectList = projects,
                        onClick = { backStack.add(ProjectDetailKey(it)) })
                }
                entry<ProjectDetailKey> { key ->
                    ProjectDetailsScreenRoute(
                        projects = projects,
                        itemId = key.id,
                        onBackClick = { backStack.removeLastOrNull() },
                        onShareClick = {}
                    )
                }
                entry<MyDonationsKey> { MyDonationsRoute() }
                entry<MoreKey> { /*  MoreScreen */ }
            }
        )
    }
}