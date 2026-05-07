package org.imageni.features.main.presentation.mian

import android.content.res.Configuration
import android.os.Build
import androidx.annotation.DrawableRes
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import kotlinx.serialization.Serializable
import org.imageni.core.components.R
import org.imageni.core.components.base.GenerateTools
import org.imageni.core.components.ui.components.GradientBorderContainer
import org.imageni.core.components.ui.theme.ImageniTheme
import org.imageni.features.main.presentation.mian.mvi.MainScreenAction
import org.imageni.features.main.presentation.mian.mvi.MainScreenSideEffect
import org.imageni.features.main.presentation.mian.mvi.MainScreenState
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect


@Serializable
data object MainScreenDestination

@RequiresApi(Build.VERSION_CODES.S)
@Composable
fun MainScreen(
    onProfile: () -> Unit,
    onHistory: () -> Unit,
    onGenerate: () -> Unit,
    viewModel: MainScreenViewModel = hiltViewModel()
) {

    val state by viewModel.collectAsState()

    viewModel.collectSideEffect { effect ->
        when (effect) {
            MainScreenSideEffect.OnNavigateToGenerate -> onGenerate()
            MainScreenSideEffect.OnNavigateToHistory -> onHistory()
            MainScreenSideEffect.OnNavigateToProfile -> onProfile()
        }
    }

    MainScreenContent(
        state = state,
        action = viewModel::dispatch
    )


}


@RequiresApi(Build.VERSION_CODES.S)
@Composable
fun MainScreenContent(
    state: MainScreenState,
    action: (MainScreenAction) -> Unit
) {

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            MainTopAppBar(
                onHistory = { action(MainScreenAction.NavigateOnHistory) },
                onProfile = { action(MainScreenAction.NavigateOnProfile) },
            )
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(start = 14.dp, end = 14.dp, bottom = 20.dp)
        ) {

            Text(
                text = "С чего начать",
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.headlineLarge
            )

            Spacer(Modifier.height(28.dp))

            Text(
                text = "Добавить фото".uppercase(),
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleSmall
            )

            Spacer(Modifier.height(12.dp))

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AddPhotoButton(
                    modifier = Modifier.weight(1f),
                    icon = R.drawable.ic_plus_24,
                    text = "Галерея",
                    onClick = {
                        action(MainScreenAction.AddFromGallery)
                    }
                )

                AddPhotoButton(
                    modifier = Modifier.weight(1f),
                    icon = R.drawable.ic_camera_24,
                    text = "Камера",
                    onClick = {
                        action(MainScreenAction.AddFromCamera)
                    }
                )
            }

            Spacer(Modifier.height(28.dp))

            Text(
                text = "Инструменты".uppercase(),
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.titleSmall
            )

            Spacer(Modifier.height(12.dp))

            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {

                items(GenerateTools.entries) { tool ->

                    VariantCard(
                        title = stringResource(tool.title),
                        subtitle = stringResource(tool.subTitle),
                        image = tool.backgroundImage,
                        onClick = {
                            action(MainScreenAction.OnVariant(tool))
                        }
                    )

                }

            }

        }

    }


}


@Composable
fun MainTopAppBar(
    onHistory: () -> Unit,
    onProfile: () -> Unit
) {

    Row(
        modifier = Modifier
            .statusBarsPadding()
            .padding(horizontal = 14.dp, vertical = 20.dp)
    ) {

        Icon(
            modifier = Modifier.clickable {
                onProfile()
            },
            painter = painterResource(R.drawable.ic_profile_24),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.weight(1F))

        Icon(
            modifier = Modifier.clickable {
                onHistory()
            },
            painter = painterResource(R.drawable.ic_history_24),
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onBackground
        )
    }

}

@Composable
fun AddPhotoButton(
    modifier: Modifier = Modifier,
    @DrawableRes icon: Int,
    text: String,
    onClick: () -> Unit
) {

    val shape = RoundedCornerShape(8.dp)

    Surface(
        modifier = modifier,
        onClick = onClick,
        shape = shape,
        color = Color.Transparent
    ) {
        GradientBorderContainer(
            modifier = Modifier.fillMaxWidth(),
            shape = shape,
            padding = PaddingValues(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center
            ) {
                Image(
                    modifier = Modifier.padding(end = 8.dp),
                    painter = painterResource(icon),
                    contentDescription = null
                )

                Spacer(Modifier.width(8.dp))

                Text(
                    text = text,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    textAlign = TextAlign.Center
                )
            }
        }
    }

}

@RequiresApi(Build.VERSION_CODES.S)
@Composable
fun VariantCard(
    title: String,
    subtitle: String,
    @DrawableRes image: Int,
    onClick: () -> Unit
) {

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .background(
                shape = RoundedCornerShape(8.dp),
                color = Color.Transparent
            ),
        contentAlignment = Alignment.BottomCenter
    ) {

        Image(
            painter = painterResource(image),
            contentDescription = null,
            modifier = Modifier.fillMaxSize()
        )

        // 👉 БЛЮР ФОНА
        Box(
            modifier = Modifier
                .matchParentSize()
                .blur(8.dp)
                .background(Color.Black.copy(alpha = 0.6f))
        )

        // 👉 БОРДЕР
        Box(
            modifier = Modifier
                .matchParentSize()
                .border(
                    1.dp,
                    Color.White.copy(alpha = 0.08f),
                    RoundedCornerShape(8.dp)
                )
        )

        Row(
            modifier = Modifier
                .fillMaxWidth()
                //.blur(8.dp)
                .border(
                    width = 1.dp,
                    color = Color.White.copy(alpha = 0.08f),
                    shape = RoundedCornerShape(8.dp)
                )
                .background(
                    color = Color.Black.copy(alpha = 0.6f),
                    shape = RoundedCornerShape(8.dp)
                )
                .padding(top = 8.dp, end = 8.dp, start = 16.dp, bottom = 16.dp)
                .clickable {
                    onClick()
                },
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Column(
                Modifier
                    .padding(top = 4.dp)
                    .weight(1f)
            ) {

                Text(
                    text = title,
                    color = MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.headlineSmall
                )

                Spacer(Modifier.height(6.dp))

                Text(
                    text = subtitle,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.72f),
                    style = MaterialTheme.typography.labelSmall
                )

            }


            GradientBorderContainer(
                modifier = Modifier.size(28.dp),
                shape = RoundedCornerShape(4.dp),
                padding = PaddingValues(6.dp),
                blur = 8.dp
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_arrow_16),
                    contentDescription = null,
                    modifier = Modifier.size(16.dp),
                    tint = MaterialTheme.colorScheme.onBackground
                )
            }

        }

    }

}


@RequiresApi(Build.VERSION_CODES.S)
@Preview(uiMode = Configuration.UI_MODE_NIGHT_NO, showBackground = true)
@Composable
fun MainScreenContentPreviewLight() {
    ImageniTheme {
        MainScreenContent(
            state = MainScreenState(),
            action = {}
        )
    }
}

@RequiresApi(Build.VERSION_CODES.S)
@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun MainScreenContentPreviewDark() {
    ImageniTheme {
        MainScreenContent(
            state = MainScreenState(),
            action = {}
        )
    }
}


