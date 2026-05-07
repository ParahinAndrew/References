package org.imageni.core.data.network.di

import android.util.Log
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.defaultRequest
import io.ktor.client.plugins.logging.DEFAULT
import io.ktor.client.plugins.logging.Logger
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.client.request.header
import io.ktor.http.ContentType
import io.ktor.http.HttpHeaders
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json
import org.imageni.core.data.BuildConfig
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object KtorModule {

    /**
     * JSON конфигурация
     */
    @Provides
    @Singleton
    fun provideJson(): Json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        encodeDefaults = false
        explicitNulls = false
    }



    /**
     * HttpClient с полной конфигурацией
     */
    @Provides
    @Singleton
    fun provideHttpClient(
        json: Json
    ): HttpClient = HttpClient() {

        expectSuccess = false

        install(ContentNegotiation) {
            json(json)
        }


        if (BuildConfig.DEBUG) {
            install(Logging) {
                logger = object : Logger {

                    private val CHUNK_SIZE = 3000

                    override fun log(message: String) {
                        if (message.length > CHUNK_SIZE) {
                            var i = 0
                            while (i < message.length) {
                                val end = (i + CHUNK_SIZE).coerceAtMost(message.length)
                                Log.i("KTOR", message.substring(i, end))
                                i = end
                            }
                        } else {
                            Log.i("KTOR", message)
                        }
                    }
                }
                level = LogLevel.BODY
            }

        }


        install(HttpTimeout) {
            requestTimeoutMillis = 15_000
            connectTimeoutMillis = 10_000
            socketTimeoutMillis = 15_000
        }


        defaultRequest {
            header(HttpHeaders.Accept, ContentType.Application.Json)
        }
    }

}