package org.imageni.core.components.ui.components

import android.annotation.SuppressLint
import android.os.Build
import android.util.Log
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.core.net.toUri

private const val GOOGLE_AUTH_ENDPOINT = "https://imageni.org/login_gg.php?go=1"
private const val GOOGLE_AUTH_ENDPOINT_ERROR = "/app.php?status=error"
private const val GOOGLE_AUTH_ENDPOINT_SUCCESS = "/app.php?status=ok"

@SuppressLint("SetJavaScriptEnabled")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GoogleBottomSheet(
    onCredentialsRetrieved: (String, String) -> Unit,
    onError: () -> Unit = {},
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    ModalBottomSheet(
        sheetState = sheetState,
        onDismissRequest = onDismiss,
        dragHandle = null
    ) {
        AndroidView(
            factory = { context ->
                WebView(context).apply {
                    settings.javaScriptEnabled = true
                    settings.userAgentString =
                        "Mozilla/5.0 (Linux; Android 10; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.120 Mobile Safari/537.36"
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                        settings.safeBrowsingEnabled = true
                    }
                    webViewClient = object : WebViewClient() {
                        override fun shouldOverrideUrlLoading(
                            view: WebView?,
                            request: WebResourceRequest?
                        ): Boolean {
                            val url = request?.url.toString()
                            Log.e("tt", "url = $url")
                            Log.e("tt", "url end with = ${url.endsWith(GOOGLE_AUTH_ENDPOINT_SUCCESS)}")
                            when {
                                url.contains(GOOGLE_AUTH_ENDPOINT_SUCCESS) -> {
                                    val result = extractUserData(url)
                                    onCredentialsRetrieved(result.first,  result.second)
                                    onDismiss()
                                    return true
                                }

                                url.contains(GOOGLE_AUTH_ENDPOINT_ERROR) -> {
                                    onError()
                                    onDismiss()
                                    return true
                                }
                            }
                            return false
                        }

                        override fun onPageFinished(view: WebView?, url: String?) {
                            super.onPageFinished(view, url)
                        }
                    }

                    loadUrl(GOOGLE_AUTH_ENDPOINT)
                }
            },
            modifier = Modifier.fillMaxSize()
        )
    }
}

private fun extractUserData(url: String): Pair<String, String> {
    val uri = url.toUri()
    val email = uri.getQueryParameter("em") ?: ""
    val password = uri.getQueryParameter("pass") ?: ""
    Log.e("tt", "email and pass = $uri")
    return email to password
}