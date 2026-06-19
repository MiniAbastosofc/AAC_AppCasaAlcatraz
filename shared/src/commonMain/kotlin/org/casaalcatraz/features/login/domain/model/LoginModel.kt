package org.casaalcatraz.features.login.domain.model

data class LoginModel(
    val success: Boolean,
    val id: Int,
    val username: String,
    val roleId: Int,
    val isActive: Boolean,
    val token: String
)