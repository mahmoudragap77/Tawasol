package com.nawa.tawasol.data

import androidx.annotation.StringRes


data class Project(
    val id: Int,
    @StringRes val badge: Int,
    @StringRes val title: Int,
    @StringRes val description: Int,
    val categoryId: Int ,
    val type: ProjectType,
    val raised: Int? = null,   // لهدف التمويل بس
    val goal: Int? = null,
    val endDate: String? = null,
    val beneficiariesPercent: Float = 0.9f,
    @StringRes val tagline: Int? = null,

    )
