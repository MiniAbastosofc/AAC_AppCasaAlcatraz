package org.casaalcatraz.features.login.di

import org.casaalcatraz.features.login.data.LoginRepositoryImpl
import org.casaalcatraz.features.login.data.remote.LoginApiService
import org.casaalcatraz.features.login.domain.model.IniciarSesionUseCase
import org.casaalcatraz.features.login.domain.model.LoginRepository
import org.casaalcatraz.features.login.presentation.LoginViewModel
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.bind
import org.koin.dsl.module

val LoginModule = module {
    // 1. Data Service
    factoryOf(::LoginApiService)

    // 2. Repository e Interfaz vinculada
    factoryOf(::LoginRepositoryImpl) bind  LoginRepository::class

    // 3. Use Case de Dominio
    factoryOf(::IniciarSesionUseCase)

    // 4. ViewModel de Presentación (Usando la extensión nativa para ViewModels)
    viewModelOf(::LoginViewModel)
}