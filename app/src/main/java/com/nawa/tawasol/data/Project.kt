package com.nawa.tawasol.data

import androidx.annotation.StringRes
import com.nawa.tawasol.R

sealed class ProjectItem() {
    data class Project(
        val id: Int,
        @StringRes val badge: Int,
        @StringRes val title: Int,
        @StringRes val description: Int,
        val type: ProjectType,
    ) : ProjectItem()

    data class ProjectWithGoal(
        val id: Int,
        @StringRes val badge: Int,
        @StringRes val title: Int,
        val type: ProjectType,
        val raised: Float? = 0.0f,   // لهدف التمويل بس
        val goal: Float? = 0.0f,
    ) : ProjectItem()
}

data class Project(
    val id: Int,
    @StringRes val badge: Int,
    @StringRes val title: Int,
    @StringRes val description: Int,
    val type: ProjectType,
    val raised: Float? = 1400f,   // لهدف التمويل بس
    val goal: Float? = 2000f,
)

val projects = listOf(
    Project(
        id = 0,
        badge = R.string.monthly,
        title = R.string.orphan_kafala,
        description = R.string.kafala_description,
        type = ProjectType.Monthly,
    ),
    Project(
        id = 1,
        badge = R.string.monthly,
        title = R.string.food_bag,
        description = R.string.food_bag_Description,
        type = ProjectType.Monthly,
    ),
    Project(
        id = 2,
        badge = R.string.season,
        title = R.string.winter_blanket,
        description = R.string.winter_blanket_description,
        type = ProjectType.Seasonal,
    ),
    Project(
        id = 3,
        badge = R.string.monthly,
        title = R.string.patient_card,
        description = R.string.patient_card_description,
        type = ProjectType.Monthly,
    ),
    Project(
        id = 4,
        badge = R.string.gaol,
        title = R.string.full_charity_hospital,
        description = R.string.full_charity_hospital_description,
        type = ProjectType.FundingGoal,
    ),
)
