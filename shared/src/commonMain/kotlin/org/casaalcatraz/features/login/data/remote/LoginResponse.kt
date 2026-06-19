package org.casaalcatraz.features.login.data.remote

import kotlinx.serialization.Serializable
import org.casaalcatraz.features.login.domain.model.LoginModel

@Serializable
class LoginResponse(
    val success: Boolean,
    val id: Int,
    val username: String,
    val roleId: Int,
    val isActive: Boolean,
    val token: String
) {
    fun toDomain(): LoginModel {
        return LoginModel(
            success = success,
            id = id,
            username = username,
            roleId = roleId,
            isActive = isActive,
            token = token
        )
    }
}


