package org.example

import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import io.ktor.server.netty.*
import io.ktor.server.routing.routing
import org.example.config.StripeConfig
import org.example.routes.paymentRoutes
import org.example.webhook.stripeWebhookRoutes

fun main(args: Array<String>) {
    EngineMain.main(args)
}

fun Application.module() {

    install(ContentNegotiation) {
        json()
    }



    StripeConfig.init(environment)

    routing {
        paymentRoutes()
        stripeWebhookRoutes()
    }
}
