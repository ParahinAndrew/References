package org.imageni.features.login.presentation.login.google

import android.annotation.SuppressLint
import android.content.Context
import android.util.Log
import android.view.View
import android.view.WindowManager
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.core.net.toUri
import com.google.android.material.R
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import org.imageni.core.data.network.main_api.MainApiConstants
import video.ai_generator.android.login.google_auth.UserEmailPassword


class GoogleAuthenticate (
    private val context: Context,
    private val onSuccess: (UserEmailPassword) -> Unit,
    private val onError: () -> Unit
) {

    @SuppressLint("SetJavaScriptEnabled")
    fun startAuthentication() {
        val bottomSheetDialog = BottomSheetDialog(context)
        val webView = WebView(context)

        bottomSheetDialog.behavior.state = BottomSheetBehavior.STATE_EXPANDED
        bottomSheetDialog.behavior.skipCollapsed = true

        webView.settings.javaScriptEnabled = true
        webView.settings.userAgentString =
            "Mozilla/5.0 (Linux; Android 10; Mobile) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.120 Mobile Safari/537.36"
        webView.settings.safeBrowsingEnabled = true
        webView.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(
                view: WebView?,
                request: WebResourceRequest?
            ): Boolean {
                val url = request?.url.toString()
                Log.d("GoogleAuthenticate", "shouldOverrideUrlLoading: $url")
                when {
                    url.contains(MainApiConstants.GOOGLE_AUTH_ENDPOINT_SUCCESS) -> {
                        handleSuccessUrl(url)
                        bottomSheetDialog.dismiss()
                        return true
                    }

                    url.contains(MainApiConstants.GOOGLE_AUTH_ENDPOINT_ERROR) -> {
                        handleErrorUrl()
                        bottomSheetDialog.dismiss()
                        return true
                    }
                }
                return false
            }

            override fun onPageFinished(view: WebView?, url: String?) {
                super.onPageFinished(view, url)
            }
        }
        webView.loadUrl(MainApiConstants.GOOGLE_AUTH_ENDPOINT)

        bottomSheetDialog.setContentView(webView)

        bottomSheetDialog.setOnShowListener {
            val parent = bottomSheetDialog.findViewById<View>(R.id.design_bottom_sheet)
            parent?.let {
                val params = it.layoutParams
                params.height = WindowManager.LayoutParams.MATCH_PARENT
                it.layoutParams = params
            }
        }

        bottomSheetDialog.show()
    }

    private fun handleSuccessUrl(url: String) {
        val userData = extractUserData(url)

        Log.d("GoogleAuthenticate", "handleSuccessUrl: $userData")
        onSuccess(userData)
    }

    private fun handleErrorUrl() {
        onError()
    }

    private fun extractUserData(url: String): UserEmailPassword {
        val uri = url.toUri()
        val email = uri.getQueryParameter("em") ?: ""
        val password = uri.getQueryParameter("pass") ?: ""
        Log.d("GoogleAuthenticate", "extractUserData email: $email, password: $password")
        return UserEmailPassword(email, password)
    }
}
