package org.imageni.features.onboarding.presentation.onboarding_screen

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBars
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import kotlinx.serialization.Serializable
import org.imageni.core.components.ui.components.MainButton
import org.imageni.core.components.ui.theme.ImageniTheme
import org.imageni.features.onboarding.R
import org.imageni.features.onboarding.presentation.onboarding_screen.mvi.OnboardingScreenAction
import org.imageni.features.onboarding.presentation.onboarding_screen.mvi.OnboardingScreenSideEffect
import org.imageni.features.onboarding.presentation.onboarding_screen.mvi.OnboardingScreenState
import org.imageni.features.onboarding.presentation.onboarding_screen.mvi.PageItemState
import org.orbitmvi.orbit.compose.collectAsState
import org.orbitmvi.orbit.compose.collectSideEffect
import org.imageni.core.components.R as CoreR


@Serializable
data object OnboardingScreenDestination

@Composable
fun OnboardingScreen(
    viewModel: OnboardingScreenViewModel = hiltViewModel(),
    onLogin: () -> Unit
) {

    val state by viewModel.collectAsState()

    viewModel.collectSideEffect { effect ->
        when (effect) {
            OnboardingScreenSideEffect.OnNavigateToLogin -> onLogin()
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        contentWindowInsets = WindowInsets.systemBars
    ) { padding ->
        OnboardingScreenContent(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            state = state,
            action = viewModel::dispatch
        )
    }

}


@Composable
fun OnboardingScreenContent(
    modifier: Modifier,
    state: OnboardingScreenState,
    action: (OnboardingScreenAction) -> Unit
) {
    val pagerState = rememberPagerState(
        initialPage = state.currentPage,
        pageCount = { state.pages.size }
    )

    val scope = rememberCoroutineScope()

    // Синхронизация pager с state.currentPage
    LaunchedEffect(state.currentPage) {
        if (pagerState.currentPage != state.currentPage) {
            pagerState.animateScrollToPage(state.currentPage)
        }
    }

    Column(
        modifier = modifier.fillMaxSize()
    ) {
        HorizontalPager(
            state = pagerState,
            userScrollEnabled = false,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
        ) { page ->
            PageItem(page = state.pages[page])
        }

        Spacer(modifier = Modifier.height(24.dp))

        PagerIndicator(
            pageCount = pagerState.pageCount,
            currentPage = state.currentPage
        )

        Spacer(modifier = Modifier.height(24.dp))

        MainButton(
            modifier = Modifier.fillMaxWidth(),
            text = "Продолжить",
            onClick = { action(OnboardingScreenAction.OnNext) }
        )

        Spacer(modifier = Modifier.height(24.dp))
    }
}


@Composable
fun PageItem(
    page: PageItemState
) {
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(14.dp, 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom
    ) {

        Spacer(modifier = Modifier.height(48.dp))

        page.gifRes?.let { res ->
            AsyncImage(
                model = ImageRequest.Builder(context)
                    .data(res)
                    .build(),
                contentDescription = null,
                modifier = Modifier.fillMaxWidth(),
                contentScale = ContentScale.Fit
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        Text(
            text = stringResource(id = page.titleId),
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = stringResource(page.descriptionId),
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center
        )
    }
}


@Composable
fun PagerIndicator(
    pageCount: Int,
    currentPage: Int
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Center
    ) {
        repeat(pageCount) { index ->
            val isSelected = index == currentPage

            Box(
                modifier = Modifier
                    .padding(horizontal = 4.dp)
                    .size(
                        width = if (isSelected) 16.dp else 8.dp,
                        height = 8.dp
                    )
                    .clip(RoundedCornerShape(10.dp))
                    .background(
                        if (isSelected)
                            MaterialTheme.colorScheme.onSurface
                        else
                            MaterialTheme.colorScheme.onSurface.copy(alpha = 0.3f)
                    )
            )
        }
    }
}


@Preview(
    showSystemUi = true,
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES
)
@Composable
fun OnboardingScreenContentPreview() {
    ImageniTheme(darkTheme = true) {
        OnboardingScreenContent(
            modifier = Modifier.fillMaxSize(),
            state = OnboardingScreenState(
                pages = listOf(
                    PageItemState(
                        R.raw.onboarding_third_screen,
                        CoreR.string.onboarding_title_3,
                        CoreR.string.onboarding_desc_3
                    )
                )
            ),
            action = {}
        )
    }

}

@Preview(
    showSystemUi = true,
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_NO
)
@Composable
fun OnboardingScreenContentPreview_Light() {
    ImageniTheme(darkTheme = false) {
        OnboardingScreenContent(
            modifier = Modifier.fillMaxSize(),
            state = OnboardingScreenState(
                pages = listOf(
                    PageItemState(
                        R.raw.onboarding_third_screen,
                        CoreR.string.onboarding_title_3,
                        CoreR.string.onboarding_desc_3
                    )
                )
            ),
            action = {}
        )
    }

}