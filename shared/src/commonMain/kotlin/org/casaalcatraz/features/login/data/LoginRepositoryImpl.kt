package org.casaalcatraz.features.login.data

import org.casaalcatraz.core.remote.ApiService
import org.casaalcatraz.features.login.data.remote.LoginApiService
import org.casaalcatraz.features.login.data.remote.LoginRequest
import org.casaalcatraz.features.login.domain.model.LoginModel
import org.casaalcatraz.features.login.domain.model.LoginRepository

class LoginRepositoryImpl(private val apiService: LoginApiService) : LoginRepository {
    override suspend fun iniciarSesion(username: String, password: String): LoginModel {
        // Creamos el request justo antes de llamar al servicio
        val request = LoginRequest(username = username, password = password)
        val response = apiService.authSuccess(request)
        return response.toDomain()
    }
}