package com.nawa.tawasol.ui.projects

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nawa.tawasol.repository.FakeProjectsRepository
import com.nawa.tawasol.repository.ProjectsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProjectsViewModel(
    initialCategoryId: Int? = null,
    private val projectsRepository: ProjectsRepository = FakeProjectsRepository()
) : ViewModel() {

    private val _uiState = MutableStateFlow(
        ProjectsUiState(selectedCategoryId = initialCategoryId)
    )
    val uiState: StateFlow<ProjectsUiState> = _uiState.asStateFlow()

    init {

        viewModelScope.launch {
            projectsRepository.getProjects().collect { list ->
                _uiState.update { state -> state.copy(projects = list) }
            }
        }


    }

    fun onCategorySelected(categoryId: Int?) {
        _uiState.update { it.copy(selectedCategoryId = categoryId) }
    }
}


