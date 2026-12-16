package com.nawa.tawasol.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.nawa.tawasol.R

data class AboutGoal(
    @DrawableRes val icon: Int,
    @StringRes val text: Int,

    )

data class AboutInfo(
    @DrawableRes val logo: Int,
    @StringRes val name: Int,
    @StringRes val location: Int,
    @StringRes val registrationTitle: Int,
    @StringRes val registrationNumber: Int,
    @StringRes val aboutUs: Int,
    val goals: List<AboutGoal>,
    @StringRes val address: Int,
    val phone: String,
    val whatsApp: String,
)

val aboutInfo = AboutInfo(
    logo = R.mipmap.ic_launcher_round,
    name = R.string.charity_name,
    location = R.string.shoha_mansoura_egypt,
    registrationTitle = R.string.org_registered_title,
    registrationNumber = R.string.org_registration_number,
    aboutUs = R.string.about_us_body,
    goals = listOf(
        AboutGoal(R.drawable.health, R.string.about_goal_hospital),
        AboutGoal(R.drawable.book, R.string.about_goal_quran_school),
        AboutGoal(R.drawable.waqf, R.string.about_goal_waqf),
    ),
    address = R.string.org_address,
    phone = "01091137944",
    whatsApp = "+201091137944",
)