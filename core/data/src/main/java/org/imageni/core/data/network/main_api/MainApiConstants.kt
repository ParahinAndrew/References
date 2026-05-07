package org.imageni.core.data.network.main_api

object MainApiConstants {

    const val BASE_URL = "https://imageni.org/"

    const val POST_REGISTRATION = "api/auth/reg.php"

    const val POST_AUTHENTICATE = "api/auth/login.php"

    var GOOGLE_AUTH_ENDPOINT = BASE_URL + "login_gg.php?go=1"
    const val GOOGLE_AUTH_ENDPOINT_ERROR = "status=error"
    const val GOOGLE_AUTH_ENDPOINT_SUCCESS = "status=ok"

}