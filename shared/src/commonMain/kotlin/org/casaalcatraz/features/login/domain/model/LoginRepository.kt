package org.casaalcatraz.features.login.domain.model

interface LoginRepository {
    suspend fun iniciarSesion(username: String, password: String): LoginModel
}