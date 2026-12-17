package com.nawa.tawasol.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import androidx.navigation3.runtime.NavKey
import com.nawa.tawasol.R


enum class BottomTabs(
    val key: NavKey,
    @StringRes val label: Int,
    @DrawableRes val icon: Int,
) {
    Home(HomeKey, R.string.home, R.drawable.home),
    Projects(ProjectsKey(), R.string.projects, R.drawable.grid),
    Donate(DonateKey, R.string.donate, R.drawable.heart),
    MyDonation(MyDonationsKey, R.string.my_donations_tab, R.drawable.donation),
    More(MoreKey, R.string.more, R.drawable.menu),
}