package org.casaalcatraz.features.login.domain.model

class IniciarSesionUseCase(private val repository: LoginRepository) {
    suspend operator fun invoke(username: String, password: String): Result<LoginModel> {
        return runCatching { repository.iniciarSesion(username, password) }
    }
}