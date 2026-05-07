package org.imageni.core.components.ui.components

import android.content.res.Configuration
import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import org.imageni.core.components.ui.theme.ImageniColor
import org.imageni.core.components.ui.theme.ImageniTheme
import org.imageni.core.components.R
import org.imageni.core.components.ui.theme.ImageniGradient

@Composable
fun MainIcon(
    @DrawableRes resId: Int,
    modifier: Modifier = Modifier,
    colorFilter: ColorFilter? = null,
    size: Dp = 20.dp
) {
    Image(
        painter = painterResource(resId),
        contentDescription = null,
        colorFilter = colorFilter,
        modifier = modifier.size(size)
    )
}

fun Modifier.toMainGradient(): Modifier {
    return graphicsLayer(alpha = 0.99f)
        .drawWithCache {
            onDrawWithContent {
                drawContent()
                drawRect(ImageniGradient.Primary, blendMode = BlendMode.SrcAtop)
            }
        }
}


@Preview(
    name = "MainIcon Dark",
    showBackground = false,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun MainIconDarkPreview() {
    ImageniTheme(
        darkTheme = true,
        dynamicColor = false
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(16.dp)
        ) {
            MainIcon(
                resId = R.drawable.ic_arrow_back
            )

            MainIcon(
                resId = R.drawable.ic_arrow_back,
                size = 24.dp
            )

            MainIcon(
                resId = R.drawable.ic_arrow_back,
                colorFilter = ColorFilter.tint(MaterialTheme.colorScheme.tertiary)
            )
        }
    }
}