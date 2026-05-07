package org.imageni.features.main.presentation.history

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
import org.imageni.features.main.presentation.history.mvi.HistoryScreenAction
import org.imageni.features.main.presentation.history.mvi.HistoryScreenSideEffect
import org.imageni.features.main.presentation.history.mvi.HistoryScreenState
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect


@Serializable
data object HistoryScreenDestination


@RequiresApi(Build.VERSION_CODES.S)
@Composable
fun HistoryScreen(
    onProfile: () -> Unit,
    onHistory: () -> Unit,
    onGenerate: () -> Unit,
    viewModel: HistoryScreenViewModel = hiltViewModel()
) {

    val state by viewModel.collectAsState()

    viewModel.collectSideEffect { effect ->
        when (effect) {
            HistoryScreenSideEffect.OnNavigateToGenerate -> onGenerate()
            HistoryScreenSideEffect.OnNavigateToHistory -> onHistory()
            HistoryScreenSideEffect.OnNavigateToProfile -> onProfile()
        }
    }

    HistoryScreenContent(
        state = state,
        action = viewModel::dispatch
    )


}


@RequiresApi(Build.VERSION_CODES.S)
@Composable
fun HistoryScreenContent(
    state: HistoryScreenState,
    action: (HistoryScreenAction) -> Unit
) {

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            HistoryTopAppBar(
                onHistory = { action(HistoryScreenAction.NavigateOnHistory) },
                onProfile = { action(HistoryScreenAction.NavigateOnProfile) },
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
                text = "История",
                color = MaterialTheme.colorScheme.onBackground,
                style = MaterialTheme.typography.headlineLarge
            )

        }

    }


}


@Composable
fun HistoryTopAppBar(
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


@RequiresApi(Build.VERSION_CODES.S)
@Preview(uiMode = Configuration.UI_MODE_NIGHT_NO, showBackground = true)
@Composable
fun HistoryScreenContentPreviewLight() {
    ImageniTheme {
        HistoryScreenContent(
            state = HistoryScreenState(),
            action = {}
        )
    }
}

@RequiresApi(Build.VERSION_CODES.S)
@Preview(uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Composable
fun HistoryScreenContentPreviewDark() {
    ImageniTheme {
        HistoryScreenContent(
            state = HistoryScreenState(),
            action = {}
        )
    }
}