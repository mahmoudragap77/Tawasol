package com.nawa.tawasol.repository

import com.nawa.tawasol.data.Project
import com.nawa.tawasol.data.projects
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.io.IOException
import kotlin.time.Duration.Companion.milliseconds

private const val SIMULATE_ERROR = false //  true عشان تجرّب شاشة الخطأ

class FakeProjectsRepository() : ProjectsRepository {

    override fun getProjects(): Flow<List<Project>> = flow {
        delay(800.milliseconds)
        if (SIMULATE_ERROR) throw IOException("fake network error")
        emit(projects)
    }
}