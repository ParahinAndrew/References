package org.imageni.core.components.base

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import org.imageni.core.components.R

enum class GenerateTools(
    val paramName: String,
    @StringRes val title: Int,
    @StringRes val subTitle: Int,
    @DrawableRes val icon: Int,
    @DrawableRes val backgroundImage: Int
) {

    GENERATE_IMAGE(
        "",
        R.string.variant_generate_images_title,
        R.string.variant_generate_images_subtitle,
        R.drawable.ic_generate_image_24,
        R.drawable.generate_img_background
    ),

    ENHANCE_QUALITY(
        "",
        R.string.variant_enhance_quality_title,
        R.string.variant_enhance_quality_subtitle,
        R.drawable.ic_enhance_quality_47,
        R.drawable.enhance_quality_background
    ),

    CREATE_BACKGROUND(
        "",
        R.string.variant_generate_backgrounds_title,
        R.string.variant_generate_backgrounds_subtitle,
        R.drawable.ic_generate_backgrounds_47,
        R.drawable.generate_backgrounds_background
    ),

    REMOVE_OBJECTS(
        "",
        R.string.variant_remove_objects_title,
        R.string.variant_remove_objects_subtitle,
        R.drawable.ic_remove_objects_47,
        R.drawable.remove_objects_background
    ),

    CHANGE_FACES(
        "",
        R.string.variant_change_faces_title,
        R.string.variant_change_faces_subtitle,
        R.drawable.ic_face_swap_24,
        R.drawable.change_faces_background
    )
}
