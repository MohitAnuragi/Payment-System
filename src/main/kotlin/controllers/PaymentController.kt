package org.example.controllers

import org.example.domain.PaymentService
import org.example.dto.CreatePaymentRequest
import org.example.dto.CreatePaymentResponse
import org.example.dto.PaymentStatusResponse

class PaymentController(
    private val service: PaymentService
) {

    fun createPayment(request: CreatePaymentRequest): CreatePaymentResponse {
        val clientSecret = service.createPayment(
            request.orderId,
            request.amount,
            request.currency
        )
        return CreatePaymentResponse(clientSecret)
    }

    fun getStatus(orderId: String): PaymentStatusResponse =
        PaymentStatusResponse(service.getStatus(orderId))
}
