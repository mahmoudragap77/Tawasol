package com.nawa.tawasol.ui.projects

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nawa.tawasol.repository.FakeProjectsRepository
import com.nawa.tawasol.repository.ProjectsRepository
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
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

    private var loadJob: Job? = null

    init {
        loadProjects()
    }

    fun onCategorySelected(categoryId: Int?) {
        _uiState.update { it.copy(selectedCategoryId = categoryId) }
    }

    fun onRetry() = loadProjects()

    private fun loadProjects() {
        loadJob?.cancel()
        loadJob = viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, isError = false) }
            projectsRepository.getProjects()
                .catch { _uiState.update { it.copy(isLoading = false, isError = true) } }
                .collect { list ->
                    _uiState.update { it.copy(projects = list, isLoading = false) }
                }
        }
    }
}


