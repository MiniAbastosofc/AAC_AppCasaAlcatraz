package org.casaalcatraz.features.dashboard.di

import org.casaalcatraz.features.dashboard.data.remote.DashboardApiService
import org.casaalcatraz.features.dashboard.data.remote.DashboardRepositoryImpl
import org.casaalcatraz.features.dashboard.domain.model.DashboardRepository
import org.casaalcatraz.features.dashboard.domain.model.GetDashboardUseCase
import org.casaalcatraz.features.dashboard.presentation.DashboardViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.dsl.bind
import org.koin.dsl.module

val DashboardModule = module {
    factoryOf(::DashboardApiService)
    //factoryOf(::DashboardRepositoryImpl)
    factoryOf(::DashboardRepositoryImpl) bind DashboardRepository::class
    factoryOf(::GetDashboardUseCase)
    factoryOf(::DashboardViewModel)
}