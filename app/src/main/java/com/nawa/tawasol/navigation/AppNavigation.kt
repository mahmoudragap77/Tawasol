package com.nawa.tawasol.navigation

import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.nawa.tawasol.data.ZAKAT_CALCULATOR_ID
import com.nawa.tawasol.data.projects
import com.nawa.tawasol.screens.AboutScreenRoute
import com.nawa.tawasol.screens.DonateScreen
import com.nawa.tawasol.screens.HomeScreenRoute
import com.nawa.tawasol.screens.MoreScreenRoute
import com.nawa.tawasol.screens.MyDonationsRoute
import com.nawa.tawasol.screens.ProjectDetailsScreenRoute
import com.nawa.tawasol.screens.ProjectsScreenRoute
import com.nawa.tawasol.ui.projects.ProjectsViewModel

private val noTransition = NavDisplay.transitionSpec {
    EnterTransition.None togetherWith ExitTransition.None
}

@Composable
fun AppNav(modifier: Modifier = Modifier) {
    val backStack = rememberNavBackStack(HomeKey)
    val featuredProjectId = rememberSaveable { projects.random().id }
    val featuredProject = remember(featuredProjectId) {
        projects.first { it.id == featuredProjectId }
    }
    val onTabSelected: (BottomTabs) -> Unit = { tab ->
        backStack.clear()
        backStack.add(tab.key)
    }

    NavDisplay(
        backStack = backStack,
        modifier = modifier,
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            rememberViewModelStoreNavEntryDecorator()
        ),

        entryProvider = entryProvider {

            entry<HomeKey>(metadata = noTransition) {
                MainScaffold(BottomTabs.Home, onTabSelected) {
                    HomeScreenRoute(
                        project = featuredProject,
                        onCategoryClick = { id ->
                            if (id != ZAKAT_CALCULATOR_ID) backStack.add(ProjectsKey(id)) // TODO: zakat calculator
                        },
                        onNotificationClick = {},
                    )
                }
            }
            entry<DonateKey>(metadata = noTransition) {
                MainScaffold(BottomTabs.Donate, onTabSelected) { DonateScreen() }
            }
            entry<ProjectsKey>(metadata = noTransition) { key ->
                MainScaffold(BottomTabs.Projects, onTabSelected) {
                    ProjectsScreenRoute(
                        viewModel = hiltViewModel<ProjectsViewModel, ProjectsViewModel.Factory>(
                            creationCallback = { factory -> factory.create(key.categoryId) }
                        ),
                        onProjectClick = { backStack.add(ProjectDetailKey(it)) }
                    )
                }
            }
            entry<ProjectDetailKey> { key ->
                ProjectDetailsScreenRoute(
                    projects = projects,
                    itemId = key.id,
                    onBackClick = { backStack.removeLastOrNull() },
                    onShareClick = {}
                )
            }
            entry<MyDonationsKey>(metadata = noTransition) {
                MainScaffold(BottomTabs.MyDonation, onTabSelected) { MyDonationsRoute() }
            }

            entry<MoreKey>(metadata = noTransition) {
                MainScaffold(BottomTabs.More, onTabSelected) {
                    MoreScreenRoute(onAboutClick = { backStack.add(AboutKey) })
                }
            }
            entry<AboutKey> {
                AboutScreenRoute(onBackClick = { backStack.removeLastOrNull() })
            }


        }
    )
}
