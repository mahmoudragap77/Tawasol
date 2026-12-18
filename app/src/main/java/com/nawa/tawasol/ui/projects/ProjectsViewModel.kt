package com.nawa.tawasol.ui.projects

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nawa.tawasol.repository.ProjectsRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedFactory
import dagger.assisted.AssistedInject
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// `initialCategoryId` comes from the navigation key at runtime, so it can't be injected
// by Hilt alone. It is marked @Assisted and passed in through the Factory below.
@HiltViewModel(assistedFactory = ProjectsViewModel.Factory::class)
class ProjectsViewModel @AssistedInject constructor(
    @Assisted initialCategoryId: Int?,
    private val projectsRepository: ProjectsRepository
) : ViewModel() {

    @AssistedFactory
    interface Factory {
        fun create(initialCategoryId: Int?): ProjectsViewModel
    }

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


