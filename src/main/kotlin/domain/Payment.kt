package org.example.domain

data class Payment(
    val orderId: String,
    val amount: Int,
    val currency: String,
    val stripeIntentId: String,
    var status: PaymentStatus
)
