package org.example.webhook

import com.stripe.model.PaymentIntent
import com.stripe.net.Webhook
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.example.domain.PaymentService
import org.example.domain.PaymentStore
import org.example.repository.InMemoryPaymentRepository
import org.example.repository.StripeRepository


import com.stripe.exception.SignatureVerificationException
import com.stripe.model.Event
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.call
import io.ktor.server.request.receiveText
import io.ktor.server.response.respond
import io.ktor.server.routing.post
import io.ktor.server.routing.routing

fun Route.stripeWebhookRoutes() {

        post("/webhooks/stripe") {

            val payload = call.receiveText() // MUST be raw
            val sigHeader = call.request.headers["Stripe-Signature"]

            if (sigHeader == null) {
                call.respond(HttpStatusCode.BadRequest)
                return@post
            }

            val webhookSecret = call.application.environment.config
                .property("stripe.webhookSecret")
                .getString()

            val event: Event = try {
                Webhook.constructEvent(payload, sigHeader, webhookSecret)
            } catch (e: SignatureVerificationException) {
                println("❌ Invalid Stripe signature")
                call.respond(HttpStatusCode.BadRequest)
                return@post
            } catch (e: Exception) {
                println("❌ Webhook error: ${e.message}")
                call.respond(HttpStatusCode.BadRequest)
                return@post
            }

            // 🔐 Handle ONLY what you care about
            when (event.type) {

                "payment_intent.succeeded" -> {
                    val intent = event.dataObjectDeserializer
                        .`object`
                        .orElse(null) as? PaymentIntent

                    if (intent != null) {
                        val orderId = intent.metadata["orderId"]
                        if (orderId != null) {
                            PaymentStore.markSucceeded(orderId)
                            println("✅ Payment SUCCEEDED for $orderId")
                        }
                    }
                }

                "payment_intent.payment_failed" -> {
                    val intent = event.dataObjectDeserializer
                        .`object`
                        .orElse(null) as? PaymentIntent

                    if (intent != null) {
                        val orderId = intent.metadata["orderId"]
                        if (orderId != null) {
                            PaymentStore.markFailed(orderId)
                            println("❌ Payment FAILED for $orderId")
                        }
                    }
                }

                else -> {
                    // 👇 VERY IMPORTANT
                    // Ignore charge.succeeded, customer.created, etc.
                    println("ℹ️ Ignored event: ${event.type}")
                }
            }

            // ✅ Stripe ONLY cares about 200 OK
            call.respond(HttpStatusCode.OK)
        }

}

