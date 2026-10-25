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
import com.nawa.tawasol.composables.DonateScreen
import com.nawa.tawasol.composables.HomeScreen
import com.nawa.tawasol.composables.ProjectDetailsScreen
import com.nawa.tawasol.composables.ProjectsScreen

data class Tab(val key: NavKey, val label: String, val icon: Painter)
@Composable
fun AppNav(modifier: Modifier = Modifier) {


    val tabs = listOf(
        Tab(HomeKey, stringResource(R.string.Home), icon = painterResource(id = R.drawable.home)),
        Tab(ProjectsKey,
            stringResource(R.string.Projects), icon = painterResource(id = R.drawable.grid)),
        Tab(DonateKey, stringResource(R.string.Donate), icon = painterResource(R.drawable.heart)),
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
                entry<ProjectsKey> { ProjectsScreen( onClick = { backStack.add(ProjectDetailKey(it)) }) }
                entry<ProjectDetailKey> {key-> ProjectDetailsScreen(id = key.id) }
            }
        )
    }
}