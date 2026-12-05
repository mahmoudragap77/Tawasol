package com.nawa.tawasol.repository

import com.nawa.tawasol.data.Donation
import com.nawa.tawasol.data.MonthlySponsorship
import kotlinx.coroutines.flow.Flow

interface DonationsRepository {

    fun getDonations(): Flow<List<Donation>>

    fun getActiveSponsorship(): Flow<MonthlySponsorship?>
}