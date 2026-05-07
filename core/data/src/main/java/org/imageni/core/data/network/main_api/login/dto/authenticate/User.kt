package org.imageni.core.data.network.main_api.login.dto.authenticate

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val active: Boolean,
    val apple_id: String?,
    val created_at: String,
    val dayly_genereted_images: Int,
    val email: String,
    val first_name: String?,
    val id: String,
    val image_generation_limit: Int,
    val is_admin: Boolean,
    val last_generated_image_at: String?,
    val last_name: String?,
    val payment_count: Int,
    val prem_t: String?,
    val reset_code: String?,
    val reset_t: String?,
    val service: Int,
    val soc: String?,
    val sub: String?,
    val sub_source: String?,
    val sub_type: String?,
    val subscribed: Boolean,
    val t_sub: String?,
    val total_generated_images: Int,
    val uid: String?,
    val uid_t: String?,
    val updated_at: String,
    val vk_id: String?
)