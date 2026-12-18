package com.nawa.tawasol.di

import com.nawa.tawasol.repository.DonationsRepository
import com.nawa.tawasol.repository.FakeDonationsRepository
import com.nawa.tawasol.repository.FakeProjectsRepository
import com.nawa.tawasol.repository.ProjectsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Tells Hilt which implementation to use for each repository interface.
 * When the real data source arrives (Room / Firebase), only the class on the
 * right side of each `@Binds` changes — ViewModels and screens stay untouched.
 */
@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindProjectsRepository(impl: FakeProjectsRepository): ProjectsRepository

    @Binds
    @Singleton
    abstract fun bindDonationsRepository(impl: FakeDonationsRepository): DonationsRepository
}
