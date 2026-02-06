package org.example.config

import com.stripe.Stripe
import io.ktor.server.application.*

object StripeConfig {

    fun init(env: ApplicationEnvironment) {
        Stripe.apiKey = env.config
            .property("stripe.secretKey")
            .getString()
    }
}
