package org.example.repository

import org.example.domain.Payment
import org.example.domain.PaymentStatus

object InMemoryPaymentRepository : PaymentRepository {

    private val store = mutableMapOf<String, Payment>()

    override fun save(payment: Payment) {
        store[payment.orderId] = payment
    }

    override fun updateStatus(orderId: String, status: PaymentStatus) {
        store[orderId]?.status = status
    }

    override fun findByOrderId(orderId: String): Payment? =
        store[orderId]
}
