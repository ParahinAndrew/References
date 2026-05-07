package org.imageni.core.components.ui.components

import android.content.res.Configuration
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import org.imageni.core.components.R
import org.imageni.core.components.ui.theme.ImageniTheme

@Composable
fun TopBarWithBackAndTitle(
    title: String,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 20.dp, horizontal = 14.dp)
    ) {
        Icon(
            modifier = Modifier.clickable(
                onClick = onBackClick
            ),
            painter = painterResource(R.drawable.ic_arrow_back),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onBackground
        )

        Text(
            text = title,
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
            modifier = Modifier.align(Alignment.Center)
        )

    }
}

@Preview(
    name = "BaseTopBar Dark",
    showBackground = false,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun TopBarWithBackAndTitleDarkPreview() {
    ImageniTheme(
        darkTheme = true,
        dynamicColor = false
    ) {
        TopBarWithBackAndTitle(
            title = "Preview title",
            onBackClick = {}
        )
    }
}

@Preview(
    name = "BaseTopBar Dark Close",
    showBackground = false,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun TopBarWithBackAndTitleDarkClosePreview() {
    ImageniTheme(
        darkTheme = true,
        dynamicColor = false
    ) {
        TopBarWithBackAndTitle(
            title = "Preview title",
            onBackClick = {}
        )
    }
}