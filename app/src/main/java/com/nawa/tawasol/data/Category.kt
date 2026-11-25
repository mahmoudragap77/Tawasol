package com.nawa.tawasol.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.nawa.tawasol.R


data class Category(
    val id: Int,
    @StringRes val name: Int,
    @DrawableRes val icon: Int,
)

val categories = listOf(
    Category(
        id = 1,
        name = R.string.category_kafalat,
        icon = R.drawable.heart
    ),
    Category(
        id = 2,
        name = R.string.food,
        icon = R.drawable.bowl
    ),
    Category(
        id = 3,
        name = R.string.health,
        icon = R.drawable.health
    ),
    Category(
        id = 4,
        name = R.string.quran,
        icon = R.drawable.book
    ),
    Category(
        id = 5,
        name = R.string.seasons,
        icon = R.drawable.moon
    ),
    Category(
        id = 6,
        name = R.string.satr,
        icon = R.drawable.chain
    ),
    Category(
        id = 7,
        name = R.string.awqaf,
        icon = R.drawable.waqf
    ),
    Category(
        id = 8,
        name = R.string.zakat_calc,
        icon = R.drawable.calculator
    ),
)