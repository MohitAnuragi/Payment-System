package org.example.dto

import kotlinx.serialization.Serializable
import org.example.domain.PaymentStatus

@Serializable
data class CreatePaymentRequest(
    val orderId: String,
    val amount: Int,
    val currency: String
)

@Serializable
data class CreatePaymentResponse(
    val clientSecret: String
)

@Serializable
data class PaymentStatusResponse(
    val status: PaymentStatus
)
