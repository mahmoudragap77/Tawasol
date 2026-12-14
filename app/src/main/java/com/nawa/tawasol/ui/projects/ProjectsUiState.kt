package com.nawa.tawasol.ui.projects

import com.nawa.tawasol.data.Category
import com.nawa.tawasol.data.Project
import com.nawa.tawasol.data.categories

data class ProjectsUiState(
    val projects: List<Project> = emptyList(),
    val selectedCategoryId: Int? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
) {
    val visibleProjects: List<Project>
        get() = selectedCategoryId?.let { id ->
            projects.filter { it.categoryId == id }
        } ?: projects

    val availableCategories: List<Category>
        get() = categories.filter { c -> projects.any { it.categoryId == c.id } }
}
