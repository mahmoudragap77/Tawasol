package com.nawa.tawasol.data

import androidx.annotation.StringRes
import com.nawa.tawasol.R


data class Project(
    val id: Int,
    @StringRes val badge: Int,
    @StringRes val title: Int,
    @StringRes val description: Int,
    val type: ProjectType,
    val raised: Int? = null,   // لهدف التمويل بس
    val goal: Int? = null,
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
        description = R.string.food_bag_description,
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
        badge = R.string.goal,
        title = R.string.full_charity_hospital,
        description = R.string.full_charity_hospital_description,
        type = ProjectType.FundingGoal,
        raised = 2000,
        goal = 50000
    ),
    Project(
        id = 5,
        badge = R.string.goal,
        title = R.string.full_charity_hospital,
        description = R.string.full_charity_hospital_description,
        type = ProjectType.FundingGoal,
        raised = 20000,
        goal = 5000
    ),
    Project(
        id = 6,
        badge = R.string.monthly,
        title = R.string.food_bag,
        description = R.string.food_bag_description,
        type = ProjectType.Monthly,
    ),
    Project(
        id = 7,
        badge = R.string.goal,
        title = R.string.full_charity_hospital,
        description = R.string.full_charity_hospital_description,
        type = ProjectType.FundingGoal,
        raised = 4000,
        goal = 15000
    ),
    Project(
        id = 8,
        badge = R.string.season,
        title = R.string.full_charity_hospital,
        description = R.string.full_charity_hospital_description,
        type = ProjectType.Seasonal,
    ),
)
