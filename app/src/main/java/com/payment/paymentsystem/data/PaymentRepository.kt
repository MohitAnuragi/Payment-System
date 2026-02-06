package com.payment.paymentsystem.data

import com.payment.paymentsystem.network.KtorClientProvider.client
import io.ktor.client.call.body
import io.ktor.client.request.get
import io.ktor.client.request.parameter


class PaymentRepository(
    private val api: PaymentApi
) {
    suspend fun createPayment(orderId: String): String {
        return api.createPayment().clientSecret

    }
    suspend fun getPaymentStatus(orderId: String): String {
        return client.get(
            "http://10.0.2.2:8080/payments/status"
        ) {
            parameter("orderId", orderId)
        }.body<Map<String, String>>()["status"]!!
    }



}
