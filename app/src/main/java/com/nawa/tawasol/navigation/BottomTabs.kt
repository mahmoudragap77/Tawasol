package com.nawa.tawasol.navigation

import androidx.navigation3.runtime.NavKey
import com.nawa.tawasol.R


enum class BottomTabs(
    val key: NavKey,
    val label: Int,
    val icon: Int,
    val isCenterAction: Boolean = false
) {
    Home(HomeKey, R.string.home, R.drawable.home),
    Projects(ProjectsKey(), R.string.projects, R.drawable.grid),
    Donate(DonateKey, R.string.donate, R.drawable.heart, true),
    MyDonation(MyDonationsKey, R.string.my_donations_tab, R.drawable.receipt),
    More(MoreKey, R.string.more, R.drawable.menu),
}