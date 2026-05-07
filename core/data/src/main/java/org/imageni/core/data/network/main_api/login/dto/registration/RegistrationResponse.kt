package org.imageni.core.data.network.main_api.login.dto.registration

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RegistrationResponse(
    val code: Int,
    val msg: String,

    val token: String?,
    @SerialName("first_login")
    val firstLogin: Boolean?,
    val user: UserDto?
)
