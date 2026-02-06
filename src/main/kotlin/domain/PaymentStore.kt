package org.example.domain

import java.util.concurrent.ConcurrentHashMap


object PaymentStore {
    private val payments = ConcurrentHashMap<String, PaymentStatus>()

    fun create(orderId: String) {
        payments[orderId] = PaymentStatus.CREATED
    }

    fun markSucceeded(orderId: String) {
        payments[orderId] = PaymentStatus.SUCCEEDED
    }

    fun markFailed(orderId: String) {
        payments[orderId] = PaymentStatus.FAILED
    }

    fun getStatus(orderId: String): PaymentStatus =
        payments[orderId] ?: PaymentStatus.CREATED
}
