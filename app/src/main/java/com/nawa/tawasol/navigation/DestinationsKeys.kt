package com.nawa.tawasol.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

@Serializable
data object HomeKey : NavKey

@Serializable
data class ProjectsKey(val categoryId: Int? = null) : NavKey


@Serializable
data object AboutKey : NavKey

@Serializable
data class ProjectDetailKey(val id: Int) : NavKey

@Serializable
data object MyDonationsKey : NavKey

@Serializable
data object MoreKey : NavKey

@Serializable
data object NotificationsKey : NavKey