package com.nawa.tawasol.navigation

import android.app.Activity
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.togetherWith
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.nawa.tawasol.data.ZAKAT_CALCULATOR_ID
import com.nawa.tawasol.data.projects
import com.nawa.tawasol.screens.AboutScreenRoute
import com.nawa.tawasol.screens.HomeScreenRoute
import com.nawa.tawasol.screens.MoreScreenRoute
import com.nawa.tawasol.screens.MyDonationsRoute
import com.nawa.tawasol.screens.NotificationsScreenRoute
import com.nawa.tawasol.screens.ProjectDetailsScreenRoute
import com.nawa.tawasol.screens.ProjectsScreenRoute
import com.nawa.tawasol.ui.projects.ProjectsViewModel

private val noTransition = NavDisplay.transitionSpec {
    EnterTransition.None togetherWith ExitTransition.None
}

@Composable
fun AppNav(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val backStack = rememberNavBackStack(HomeKey)
    val featuredProjectId = rememberSaveable { projects.random().id }
    val featuredProject = remember(featuredProjectId) {
        projects.first { it.id == featuredProjectId }
    }
    val tabKeys = remember { BottomTabs.entries.map { it.key } }

    val onTabSelected: (BottomTabs) -> Unit = { tab ->
        if (backStack.lastOrNull() != tab.key) {
            backStack.remove(tab.key)
            backStack.add(tab.key)
        }
    }

    NavDisplay(
        backStack = backStack,
        modifier = modifier,
        onBack = {
            val current = backStack.lastOrNull()
            when {
                // الرئيسية: اخرج من التطبيق
                current == HomeKey -> (context as? Activity)?.finish()

                // أي تاب تاني: ارجع للرئيسية (والتابات التانية تفضل محفوظة)
                current in tabKeys -> {
                    backStack.remove(HomeKey)
                    backStack.add(HomeKey)
                }

                // أي شاشة تانية (تفاصيل، إشعارات، عن الجمعية، فئة): ارجع خطوة
                else -> backStack.removeLastOrNull()
            }
        },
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
                        onNotificationClick = { backStack.add(NotificationsKey) },
                    )
                }
            }

            entry<ProjectsKey>(metadata = noTransition) { key ->
                MainScaffold(BottomTabs.Projects, onTabSelected) {
                    ProjectsScreenRoute(
                        viewModel = viewModel { ProjectsViewModel(key.categoryId) },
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
                    MoreScreenRoute(
                        onAboutClick = { backStack.add(AboutKey) },
                        onNotificationsClick = { backStack.add(NotificationsKey) },
                    )
                }
            }
            entry<AboutKey> {
                AboutScreenRoute(onBackClick = { backStack.removeLastOrNull() })
            }
            entry<NotificationsKey> {
                NotificationsScreenRoute(onBackClick = { backStack.removeLastOrNull() })
            }


        }
    )
}
