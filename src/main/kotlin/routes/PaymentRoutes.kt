package org.example.routes

import com.stripe.model.PaymentIntent
import com.stripe.param.PaymentIntentCreateParams
import dto.CreatePaymentResponse
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.example.controllers.PaymentController
import org.example.domain.PaymentService
import org.example.domain.PaymentStore
import org.example.dto.CreatePaymentRequest
import org.example.repository.InMemoryPaymentRepository
import org.example.repository.StripeRepository

fun Route.paymentRoutes() {

    val controller = PaymentController(
        PaymentService(
            StripeRepository(),
            InMemoryPaymentRepository
        )
    )

//    post("/payments/create") {
//        val request = call.receive<CreatePaymentRequest>()
//        call.respond(controller.createPayment(request))
//    }
    post("/payments/create") {
        val request = call.receive<CreatePaymentRequest>()

        PaymentStore.create(request.orderId)

        val params = PaymentIntentCreateParams.builder()
            .setAmount(request.amount.toLong())
            .setCurrency(request.currency)
            .putMetadata("orderId", request.orderId)
            .setAutomaticPaymentMethods(
                PaymentIntentCreateParams.AutomaticPaymentMethods.builder()
                    .setEnabled(true)
                    .build()
            )
            .build()

        val intent = PaymentIntent.create(params)

        call.respond(
            CreatePaymentResponse(clientSecret = intent.clientSecret)
        )
    }


//    get("/payments/status") {
//        val orderId = call.request.queryParameters["orderId"]!!
//        call.respond(controller.getStatus(orderId))
//    }
    get("/payments/status") {
        val orderId = call.request.queryParameters["orderId"]
            ?: return@get call.respond(HttpStatusCode.BadRequest)

        call.respond(
            mapOf(
                "status" to PaymentStore.getStatus(orderId).name
            )
        )
    }

    get("/") {
        call.respondText("Backend is running 🚀")
    }
}
