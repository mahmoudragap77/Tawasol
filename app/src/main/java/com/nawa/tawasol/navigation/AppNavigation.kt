package com.nawa.tawasol.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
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
import com.nawa.tawasol.data.projects
import com.nawa.tawasol.screens.DonateScreen
import com.nawa.tawasol.screens.HomeScreen
import com.nawa.tawasol.screens.MyDonationsRoute
import com.nawa.tawasol.screens.ProjectDetailsScreenRoute
import com.nawa.tawasol.screens.ProjectsScreen

data class Tab(val key: NavKey, val label: String, val icon: Painter)

@Composable
fun AppNav(modifier: Modifier = Modifier) {


    val tabs = listOf(
        Tab(HomeKey, stringResource(R.string.home), icon = painterResource(id = R.drawable.home)),
        Tab(
            ProjectsKey,
            stringResource(R.string.projects), icon = painterResource(id = R.drawable.grid)
        ),
        Tab(DonateKey, stringResource(R.string.donate), icon = painterResource(R.drawable.heart)),
        Tab(
            MyDonationsKey,
            stringResource(R.string.my_donations_title),
            icon = painterResource(R.drawable.calculator),
        ),
    )
    val backStack = rememberNavBackStack(HomeKey)
    var selectedTab by rememberSaveable { mutableIntStateOf(0) }
    val currentKey = backStack.lastOrNull()
    val featuredProjectId = rememberSaveable { projects.random().id }
    val featuredProject = remember(featuredProjectId) {
        projects.first { it.id == featuredProjectId }
    }
    Scaffold(
        modifier = Modifier,
        bottomBar = {
            if (currentKey !is ProjectDetailKey) {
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
            }
        )
    }
}