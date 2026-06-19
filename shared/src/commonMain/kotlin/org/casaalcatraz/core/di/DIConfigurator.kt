package org.casaalcatraz.core.di

import org.casaalcatraz.features.dashboard.di.DashboardModule
import org.casaalcatraz.features.login.di.LoginModule
import org.koin.core.context.startKoin
import org.koin.core.module.Module
import org.koin.dsl.KoinAppDeclaration

expect fun platformModule(): Module

fun initKoin(config: KoinAppDeclaration? = null) {
    startKoin {
        config?.invoke(this)
        modules(
            dataModule,
            LoginModule,
            DashboardModule,
            platformModule()
        )
    }
}