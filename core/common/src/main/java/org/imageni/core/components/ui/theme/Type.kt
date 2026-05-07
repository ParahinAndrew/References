package org.imageni.core.components.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import org.imageni.core.components.R

val AppFontFamily = FontFamily(
    Font(R.font.sf_pro_text_regular, FontWeight.Normal),
    Font(R.font.sf_pro_text_medium, FontWeight.Medium),
    Font(R.font.sf_pro_text_semibold, FontWeight.SemiBold),
    Font(R.font.sf_pro_text_light, FontWeight.Light)
)

val AppTypography = Typography(

    // H1
    headlineLarge = TextStyle(
        fontFamily = AppFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 24.sp,
        lineHeight = 28.sp
    ),

    // H2
    headlineMedium = TextStyle(
        fontFamily = AppFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 18.sp,
        lineHeight = 24.sp
    ),

    // H3
    headlineSmall = TextStyle(
        fontFamily = AppFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 20.sp
    ),

    // H4 (uppercase в UI)
    titleSmall = TextStyle(
        fontFamily = AppFontFamily,
        fontWeight = FontWeight.Light,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),

    // Text 14 Medium
    bodyLarge = TextStyle(
        fontFamily = AppFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 18.sp
    ),

    // Text 14 Regular
    bodyMedium = TextStyle(
        fontFamily = AppFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 18.sp
    ),

    // Text 14 Light
    bodySmall = TextStyle(
        fontFamily = AppFontFamily,
        fontWeight = FontWeight.Light,
        fontSize = 14.sp,
        lineHeight = 18.sp
    ),

    // Text 12 SemiBold
    labelLarge = TextStyle(
        fontFamily = AppFontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),

    // Text 12 Medium
    labelMedium = TextStyle(
        fontFamily = AppFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),

    // Text 12 Regular
    labelSmall = TextStyle(
        fontFamily = AppFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp
    )
)

object AppTextStyles {

    val Signature10Medium = TextStyle(
        fontFamily = AppFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 10.sp,
        lineHeight = 14.sp
    )

    val Signature10Light = TextStyle(
        fontFamily = AppFontFamily,
        fontWeight = FontWeight.Light,
        fontSize = 10.sp,
        lineHeight = 14.sp
    )

    val Signature8Medium = TextStyle(
        fontFamily = AppFontFamily,
        fontWeight = FontWeight.Medium,
        fontSize = 8.sp,
        lineHeight = 12.sp
    )
}

/*object HeaderTextStyle {
    val LargeBold = TextStyle(
        fontFamily = FontFamily(
            Font(
                resId = R.font.manrope_bold,
                weight = FontWeight.Bold,
            )
        ),
        lineHeight = 20.sp,
        fontSize = 18.sp,
        letterSpacing = 0.25.sp
    )

    val MediumBold = TextStyle(
        fontFamily = FontFamily(
            Font(
                resId = R.font.manrope_bold,
                weight = FontWeight.Bold,
            )
        ),
        lineHeight = 20.sp,
        fontSize = 16.sp,
        letterSpacing = 0.25.sp
    )

    val SmallBold = TextStyle(
        fontFamily = FontFamily(
            Font(
                resId = R.font.manrope_bold,
                weight = FontWeight.Bold,
            )
        ),
        lineHeight = 20.sp,
        fontSize = 14.sp,
        letterSpacing = 0.25.sp
    )

    val XSmallSemibold = TextStyle(
        fontFamily = FontFamily(
            Font(
                resId = R.font.manrope_semibold,
                weight = FontWeight.W600,
            )
        ),
        fontSize = 14.sp,
        letterSpacing = 0.25.sp
    )

    val XXSmallRegular = TextStyle(
        fontFamily = FontFamily(
            Font(
                resId = R.font.manrope_regular,
                weight = FontWeight.W400,
            )
        ),
        fontSize = 12.sp,
        letterSpacing = 0.25.sp
    )
}

object BaseTextStyle {
    val LargeRegular = TextStyle(
        fontFamily = FontFamily(
            Font(
                resId = R.font.manrope_regular,
                weight = FontWeight.W400,
            )
        ),
        fontSize = 14.sp,
        letterSpacing = 0.25.sp
    )

    val MediumMedium = TextStyle(
        fontFamily = FontFamily(
            Font(
                resId = R.font.manrope_medium,
                weight = FontWeight.W500,
            )
        ),
        fontSize = 12.sp,
        letterSpacing = 0.25.sp
    )

    val SmallRegular = TextStyle(
        fontFamily = FontFamily(
            Font(
                resId = R.font.manrope_regular,
                weight = FontWeight.W400,
            )
        ),
        fontSize = 12.sp,
        letterSpacing = 0.25.sp
    )

    val XSmallRegular = TextStyle(
        fontFamily = FontFamily(
            Font(
                resId = R.font.manrope_regular,
                weight = FontWeight.W400,
            )
        ),
        fontSize = 10.sp,
        letterSpacing = 0.25.sp
    )

    val TinyLight = TextStyle(
        fontFamily = FontFamily(
            Font(
                resId = R.font.manrope_light,
                weight = FontWeight.W300,
            )
        ),
        fontSize = 10.sp,
        letterSpacing = 0.25.sp
    )
}

object ButtonTextStyle {
    val LargeSemibold = TextStyle(
        fontFamily = FontFamily(
            Font(
                resId = R.font.manrope_semibold,
                weight = FontWeight.W600,
            )
        ),
        lineHeight = 20.sp,
        fontSize = 16.sp
    )

    val MediumRegular = TextStyle(
        fontFamily = FontFamily(
            Font(
                resId = R.font.manrope_regular,
                weight = FontWeight.W400,
            )
        ),
        lineHeight = 14.sp * 1.2,
        fontSize = 14.sp,
        letterSpacing = 0.25.sp
    )

    val SmallBold = TextStyle(
        fontFamily = FontFamily(
            Font(
                resId = R.font.manrope_bold,
                weight = FontWeight.W700,
            )
        ),
        lineHeight = 12.sp * 1.2,
        fontSize = 12.sp,
        letterSpacing = 0.25.sp
    )
}*/

