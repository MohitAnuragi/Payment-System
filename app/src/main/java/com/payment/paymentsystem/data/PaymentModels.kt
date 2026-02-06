package com.payment.paymentsystem.data


import kotlinx.serialization.Serializable

@Serializable
data class CreatePaymentResponse(
    val clientSecret: String
)

@Serializable
data class CreatePaymentRequest(
    val orderId: String,
    val amount: Int,
    val currency: String
)