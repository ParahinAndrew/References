package org.imageni.core.components.ui.components

import android.view.View
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.AndroidView
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentContainerView
import ru.cloudpayments.sdk.ui.dialogs.ThreeDsDialogFragment

@Composable
fun ThreeDsScreen(
    acsUrl: String ,
    paReq: String,
    md: String
) {
    AndroidView(
        factory = { context ->
            FragmentContainerView(context).apply {
                id = View.generateViewId()
            }
        },
        update = { view ->
            val activity = view.context as FragmentActivity

            val fragment = ThreeDsDialogFragment.newInstance(acsUrl, paReq, md)
            fragment.show(activity.supportFragmentManager, null)
        },
        modifier = Modifier.fillMaxSize()
    )

}