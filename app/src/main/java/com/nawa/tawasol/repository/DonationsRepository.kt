package com.nawa.tawasol.repository

import com.nawa.tawasol.data.Donation
import com.nawa.tawasol.data.MonthlySponsorship
import kotlinx.coroutines.flow.Flow

interface DonationsRepository {

    fun getDonation(): Flow<List<Donation>>

    fun getActiveSponsorShip(): Flow<MonthlySponsorship?>
}