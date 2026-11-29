package com.nawa.tawasol.data

import androidx.annotation.StringRes
import com.nawa.tawasol.R

data class ImpactStat(
    @StringRes val value: Int,
    @StringRes val label: Int,
)

val impactStats = listOf(
    ImpactStat(R.string.impact_hundreds, R.string.impact_families_monthly),
    ImpactStat(R.string.impact_thousands, R.string.impact_people_monthly),
    ImpactStat(R.string.impact_tens, R.string.impact_years_of_giving),
)