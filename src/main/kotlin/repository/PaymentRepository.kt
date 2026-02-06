package org.example.repository

import org.example.domain.Payment
import org.example.domain.PaymentStatus

interface PaymentRepository {
    fun save(payment: Payment)
    fun updateStatus(orderId: String, status: PaymentStatus)
    fun findByOrderId(orderId: String): Payment?
}
