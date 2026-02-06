package com.payment.paymentsystem.network

import io.ktor.client.HttpClient
import io.ktor.client.engine.okhttp.OkHttp
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.plugins.logging.LogLevel
import io.ktor.client.plugins.logging.Logging
import io.ktor.serialization.kotlinx.json.json

object KtorClientProvider {

    val client = HttpClient(OkHttp) {

        install(ContentNegotiation) {
            json()
        }

        install(Logging) {
            level = LogLevel.BODY
        }
    }
}
