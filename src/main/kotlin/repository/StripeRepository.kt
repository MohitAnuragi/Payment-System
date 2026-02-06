package org.example.repository

import com.stripe.model.PaymentIntent
import com.stripe.param.PaymentIntentCreateParams

class StripeRepository {

    fun createPaymentIntent(
        amount: Int,
        currency: String,
        orderId: String
    ): PaymentIntent {

        val params = PaymentIntentCreateParams.builder()
            .setAmount(amount.toLong())
            .setCurrency(currency)
            .setAutomaticPaymentMethods(
                PaymentIntentCreateParams.AutomaticPaymentMethods
                    .builder()
                    .setEnabled(true)
                    .build()
            )
            .putMetadata("orderId", orderId)
            .build()

        return PaymentIntent.create(params)
    }
}
