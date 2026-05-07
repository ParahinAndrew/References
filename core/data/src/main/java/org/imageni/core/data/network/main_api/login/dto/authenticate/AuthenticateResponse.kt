package org.imageni.core.data.network.main_api.login.dto.authenticate

import kotlinx.serialization.Serializable

@Serializable
data class AuthenticateResponse(
    val code: Int,
    val msg: String,
    val token: String,
    val user: User
)