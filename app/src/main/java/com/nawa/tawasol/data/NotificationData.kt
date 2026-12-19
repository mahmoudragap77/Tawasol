package com.nawa.tawasol.data

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.nawa.tawasol.R
import java.time.LocalDate
import java.time.LocalTime

enum class NotificationType(@DrawableRes val icon: Int) {
    DonationConfirmed(R.drawable.check),
    FridaySadaqa(R.drawable.moon),
    CharityUpdate(R.drawable.heart),
    MonthlyReminder(R.drawable.repeat),
}

data class AppNotification(
    val id: Int,
    val type: NotificationType,
    @StringRes val title: Int,
    @StringRes val body: Int,
    val date: LocalDate,
    val time: LocalTime,
    val isRead: Boolean = false,
) {
    // Derived from the date, never stored.
    val isToday: Boolean get() = date == LocalDate.now()
}

val notifications = listOf(
    AppNotification(
        id = 1,
        type = NotificationType.DonationConfirmed,
        title = R.string.notif_donation_confirmed_title,
        body = R.string.notif_donation_confirmed_body,
        date = LocalDate.now(),
        time = LocalTime.of(9, 30),
    ),
    AppNotification(
        id = 2,
        type = NotificationType.FridaySadaqa,
        title = R.string.friday,
        body = R.string.friday_donate_little_is_enough,
        date = LocalDate.now(),
        time = LocalTime.of(7, 0),
        isRead = true,
    ),
    AppNotification(
        id = 3,
        type = NotificationType.CharityUpdate,
        title = R.string.notif_charity_update_title,
        body = R.string.notif_charity_update_body,
        date = LocalDate.now().minusDays(3),
        time = LocalTime.of(12, 0),
        isRead = true,
    ),
    AppNotification(
        id = 4,
        type = NotificationType.MonthlyReminder,
        title = R.string.notif_monthly_title,
        body = R.string.notif_monthly_body,
        date = LocalDate.now().minusDays(9),
        time = LocalTime.of(10, 0),
        isRead = true,
    ),
)
