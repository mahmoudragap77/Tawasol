package com.nawa.tawasol.data

import com.nawa.tawasol.R

val defaultAmounts = listOf(100, 200, 300, 500)
const val DEFAULT_AMOUNT = 200

val featuredAmounts = listOf(20, 50, 100, 200)
const val FEATURED_DEFAULT_AMOUNT = 50
const val ZAKAT_CALCULATOR_ID = 8
val donationAmounts = listOf(20, 50, 100, 200, 500)

const val WALLET_NUMBER = "01000000000"
val projects = listOf(
    Project(
        id = 0,
        badge = R.string.monthly,
        title = R.string.orphan_kafala,
        description = R.string.kafala_description,
        type = ProjectType.Monthly,
        categoryId = 1,
        tagline = R.string.orphan_kafala_tagline,
    ),
    Project(
        id = 1,
        badge = R.string.monthly,
        title = R.string.food_bag,
        description = R.string.food_bag_description,
        type = ProjectType.Monthly,
        categoryId = 2,
        tagline = R.string.food_bank_tagline,
    ),
    Project(
        id = 2,
        badge = R.string.season,
        title = R.string.winter_blanket,
        description = R.string.winter_blanket_description,
        type = ProjectType.Seasonal,
        categoryId = 5,
        raised = 2000,
        goal = 5000,
        endDate = "20/01/2027",
        tagline = R.string.winter_blanket_tagline,
    ),
    Project(
        id = 3,
        badge = R.string.monthly,
        title = R.string.patient_card,
        description = R.string.patient_card_description,
        type = ProjectType.Monthly,
        categoryId = 3,
    ),
    Project(
        id = 4,
        badge = R.string.goal,
        title = R.string.full_charity_hospital,
        description = R.string.full_charity_hospital_description,
        type = ProjectType.FundingGoal,
        categoryId = 3,
        raised = 2000,
        goal = 50000,
    ),
    Project(
        id = 5,
        badge = R.string.goal,
        title = R.string.full_charity_hospital,
        description = R.string.full_charity_hospital_description,
        type = ProjectType.FundingGoal,
        categoryId = 3,
        raised = 20000,
        goal = 5000,
    ),
    Project(
        id = 6,
        badge = R.string.monthly,
        title = R.string.quran_circles,
        description = R.string.quran_circles_description,
        type = ProjectType.Monthly,
        categoryId = 4,
        tagline = R.string.quran_circles_tagline,
    ),
    Project(
        id = 7,
        badge = R.string.goal,
        title = R.string.satr_marriage,
        description = R.string.satr_marriage_description,
        type = ProjectType.FundingGoal,
        categoryId = 6,
        raised = 12000,
        goal = 30000,
    ),
    Project(
        id = 8,
        badge = R.string.goal,
        title = R.string.waqf_well,
        description = R.string.waqf_well_description,
        type = ProjectType.FundingGoal,
        categoryId = 7,
        raised = 8000,
        goal = 25000,
        tagline = R.string.waqf_well_tagline,
    ),
)