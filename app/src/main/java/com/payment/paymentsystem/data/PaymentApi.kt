package com.payment.paymentsystem.data

import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType

class PaymentApi(private val client: HttpClient) {

    suspend fun createPayment(): CreatePaymentResponse {
        return client.post("https://unnomadic-tawanda-nonornamentally.ngrok-free.dev/payments/create") {
            contentType(ContentType.Application.Json)
            setBody(
                CreatePaymentRequest(
                    orderId = "order_${System.currentTimeMillis()}",
                    amount = 1999,
                    currency = "usd"
                )
            )
        }.body()
    }
}
