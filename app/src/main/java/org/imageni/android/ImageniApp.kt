package org.imageni.android

import android.app.Application
import dagger.hilt.android.HiltAndroidApp
import javax.inject.Inject

@HiltAndroidApp
class ImageniApp : Application() {

    /*@Inject
    lateinit var prefStore: ShittyPrefStore*/

    override fun onCreate() {
        super.onCreate()
//        AppMetrica.activate(this, AppMetricaConfig.newConfigBuilder(APP_METRICA_KEY)
//                .build()
//        )

        /*if (prefStore.getIsPremium()) {
            PushTopicHelper.onSubTopic()
        } else {
            PushTopicHelper.onNonSubTopic()
        }*/
    }

    private companion object {
        const val APP_METRICA_KEY = "ad7439dd-f873-4760-8085-e4b3d4564ed9"
    }
}