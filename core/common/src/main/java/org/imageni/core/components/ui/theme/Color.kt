package org.imageni.core.components.ui.theme

import androidx.compose.ui.graphics.Color

object ImageniColor {
    // Primary
    val Primary = Color(0xFF58E877)
    val PrimaryGradientColors = listOf(
        Color(0xFF58E877),
        Color(0xFFFFFBA1)
    )
    // Background
    val BackgroundLight = Color(0xFFF9F9F9)
    val BackgroundDark = Color(0xFF0F0F0F)

    // Text
    val MainTextLight = Color(0xFF141414)
    val SecondaryTextLight = Color(0xFF141414)
    val MainTextDark = Color(0xFFF0F6F3)
    val SecondaryTextDark = Color(0xFFF0F0F0)

    // Icons
    val MainIconLight = Color(0xFF141414)
    val MainIconDark = Color(0xFFF0F6F3)

    // Containers
    val MainContainerLight = Color(0xFFF2F2F2)
    val MainContainerDark = Color(0xFF151515)

    val SecondaryContainer = Color(0x99000000) // 60% black

    // Stroke
    val MainStrokeLight = Color(0x14000000) // 8% black
    val MainStrokeDark = Color(0x14FFFFFF)  // 8% white

    // Add White
    val AddWhiteLight = Color(0xFFF9F9F9)
    val AddWhiteDark = Color(0xFFF0F6F3)

    // Error
    val Error = Color(0xFFFF3B3B)
}