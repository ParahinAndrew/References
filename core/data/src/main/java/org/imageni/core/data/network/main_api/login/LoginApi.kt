package org.imageni.core.data.network.main_api.login


import io.ktor.client.HttpClient
import io.ktor.client.request.forms.MultiPartFormDataContent
import io.ktor.client.request.forms.formData
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import org.imageni.core.data.network.main_api.MainApiConstants
import javax.inject.Inject

class LoginApi @Inject constructor(
    private val client: HttpClient
) {

    suspend fun registration(email: String, password: String): HttpResponse =
        client.post(MainApiConstants.BASE_URL + MainApiConstants.POST_REGISTRATION) {

            setBody(
                MultiPartFormDataContent(
                    formData {
                        append("em", email)
                        append("pass", password)
                    }
                )
            )

        }

    suspend fun authenticate(email: String, password: String): HttpResponse =
        client.post(MainApiConstants.BASE_URL + MainApiConstants.POST_AUTHENTICATE) {
            setBody(
                MultiPartFormDataContent(
                    formData {
                        append("em", email)
                        append("pass", password)
                    }
                )
            )
        }
}