package org.casaalcatraz.features.login.data.remote

import kotlinx.serialization.Serializable

@Serializable
data class LoginRequest(
    val username: String, // O "user", ajústalo al nombre exacto que te pide tu API
    val password: String
)