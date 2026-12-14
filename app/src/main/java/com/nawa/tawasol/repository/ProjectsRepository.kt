package com.nawa.tawasol.repository

import com.nawa.tawasol.data.Project
import kotlinx.coroutines.flow.Flow

interface  ProjectsRepository{
    fun getProjects() : Flow<List<Project>>
}


