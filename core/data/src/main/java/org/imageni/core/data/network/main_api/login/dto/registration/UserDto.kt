package org.imageni.core.data.network.main_api.login.dto.registration

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class UserDto(
    val id: Int,
    val email: String,
    @SerialName("is_admin")
    val isAdmin: Int?,
    val active: Boolean,
    val subscribed: Int?,
    val service: Int?,
    @SerialName("payment_count")
    val paymentCount: Int?,

    @SerialName("image_generation_limit")
    val imageGenerationLimit: Int?,
    @SerialName("dayly_genereted_images")
    val daylyGeneratedImages: Int?,
    @SerialName("total_generated_images")
    val totalGeneratedImages: Int?,

    @SerialName("last_generated_image_at")
    val lastGeneratedImageAt: String?,

    @SerialName("created_at")
    val createdAt: String?,
    @SerialName("updated_at")
    val updatedAt: String?,

    @SerialName("first_name")
    val firstName: String?,
    @SerialName("last_name")
    val lastName: String?,
    val soc: String?,
    @SerialName("vk_id")
    val vkId: String?
)
