package org.example.domain

import org.example.repository.PaymentRepository
import org.example.repository.StripeRepository

class PaymentService(
    private val stripeRepo: StripeRepository,
    private val paymentRepo: PaymentRepository
) {

    fun createPayment(orderId: String, amount: Int, currency: String): String {

        // server-side validation
        require(amount > 0)
        require(currency.isNotBlank())

        val intent = stripeRepo.createPaymentIntent(
            amount, currency, orderId
        )

        paymentRepo.save(
            Payment(
                orderId = orderId,
                amount = amount,
                currency = currency,
                stripeIntentId = intent.id,
                status = PaymentStatus.CREATED
            )
        )

        return intent.clientSecret
            ?: throw IllegalStateException("Missing client secret")
    }

    fun markSucceeded(orderId: String) {
        paymentRepo.updateStatus(orderId, PaymentStatus.SUCCEEDED)
    }

    fun markFailed(orderId: String) {
        paymentRepo.updateStatus(orderId, PaymentStatus.FAILED)
    }

    fun getStatus(orderId: String): PaymentStatus =
        paymentRepo.findByOrderId(orderId)?.status
            ?: PaymentStatus.FAILED
}
