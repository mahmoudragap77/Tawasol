package com.nawa.tawasol.screens

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.nawa.tawasol.ui.projects.ProjectsViewModel

@Composable
fun ProjectsScreenRoute(
    viewModel: ProjectsViewModel,
    onProjectClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    ProjectsScreen(
        projects = state.visibleProjects,
        categories = state.availableCategories,
        selectedCategoryId = state.selectedCategoryId,
        onCategorySelected = viewModel::onCategorySelected,
        onProjectClick = onProjectClick,
        onSearchClick = { /* TODO: search */ },
        modifier = modifier.fillMaxSize(),
        isLoading = state.isLoading,
        isError = state.isError,
        onRetryClick = viewModel::onRetry,
    )
}