package com.nawa.tawasol.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.nawa.tawasol.R
import com.nawa.tawasol.components.AppFilterChip
import com.nawa.tawasol.components.EmptyView
import com.nawa.tawasol.components.ErrorView
import com.nawa.tawasol.components.HeaderIcon
import com.nawa.tawasol.components.LoadingView
import com.nawa.tawasol.components.ProjectCard
import com.nawa.tawasol.data.Category
import com.nawa.tawasol.data.Project
import com.nawa.tawasol.data.categories
import com.nawa.tawasol.data.projects
import com.nawa.tawasol.ui.theme.TawasolTheme


@Composable
fun ProjectsScreen(
    projects: List<Project>,
    categories: List<Category>,
    selectedCategoryId: Int?,
    isLoading: Boolean,
    isError: Boolean,
    onRetryClick: () -> Unit,
    onCategorySelected: (Int?) -> Unit,
    onProjectClick: (Int) -> Unit,
    onSearchClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.projects_list),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )
            HeaderIcon(
                painter = painterResource(R.drawable.search),
                description = stringResource(R.string.search),
                onClick = onSearchClick
            )
        }
        CategoryFilterChips(
            categories = categories,
            selectedCategoryId = selectedCategoryId,
            onCategorySelected = onCategorySelected,
            modifier = Modifier.padding(vertical = 16.dp),
        )

        val contentModifier = Modifier
            .weight(1f)
            .fillMaxWidth()

        when {
            isLoading -> LoadingView(contentModifier)
            isError -> ErrorView(
                message = stringResource(R.string.error_generic),
                onRetryClick = onRetryClick,
                modifier = contentModifier,
            )

            projects.isEmpty() -> EmptyView(
                message = stringResource(R.string.no_projects_in_category),
                modifier = contentModifier,
            )

            else -> LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 20.dp, vertical = 4.dp),
            ) {
                items(projects, key = { it.id }) { project ->
                    ProjectCard(
                        category = project.type,
                        badge = project.badge,
                        title = stringResource(project.title),
                        description = stringResource(project.description),
                        raised = project.raised,
                        goal = project.goal,
                        onClick = { onProjectClick(project.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun CategoryFilterChips(
    categories: List<Category>,
    selectedCategoryId: Int?,
    onCategorySelected: (Int?) -> Unit,
    modifier: Modifier = Modifier,
) {

    LazyRow(
        modifier = modifier
            .fillMaxWidth()
            .selectableGroup(),
        contentPadding = PaddingValues(horizontal = 20.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item(key = "all") {
            AppFilterChip(
                text = stringResource(R.string.filter_all),
                selected = selectedCategoryId == null,
                onClick = { onCategorySelected(null) }
            )
        }
        items(categories, key = { it.id })
        { category ->
            AppFilterChip(
                text = stringResource(category.name),
                selected = category.id == selectedCategoryId,
                onClick = { onCategorySelected(category.id) }
            )

        }
    }


}

@Preview(showSystemUi = true, locale = "ar")
@Composable
fun ChipPreview() {

    TawasolTheme {
        CategoryFilterChips(
            categories = categories,
            selectedCategoryId = null,
            onCategorySelected = { },

            )
    }
}

@Preview(showSystemUi = true, locale = "ar")
@Composable
private fun ProjectsScreenPreview() {
    TawasolTheme {
        ProjectsScreen(
            onProjectClick = {},
            onSearchClick = {},
            projects = projects,
            onCategorySelected = {},
            selectedCategoryId = null,
            categories = categories,
            isLoading = false,
            isError = false,
            onRetryClick = {}
        )
    }
}