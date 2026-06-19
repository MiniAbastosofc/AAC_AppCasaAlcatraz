package org.casaalcatraz.features.login.data.remote

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class LoginApiService(private val client: HttpClient) {
    suspend fun authSuccess(request: LoginRequest): LoginResponse {
        return client.post("auth/login") {
            contentType(ContentType.Application.Json)
            setBody(request) // Aquí enviamos el JSON con usuario y contraseña
        }.body()
    }
}