package com.nawa.tawasol.repository

import com.nawa.tawasol.data.Project
import com.nawa.tawasol.data.projects
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

class FakeProjectsRepository() : ProjectsRepository {

    override fun getProjects(): Flow<List<Project>> = flowOf(projects)


}