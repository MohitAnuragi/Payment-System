package com.payment.paymentsystem.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.payment.paymentsystem.data.PaymentApi
import com.payment.paymentsystem.data.PaymentRepository
import com.payment.paymentsystem.network.KtorClientProvider
import com.stripe.android.paymentsheet.PaymentSheet
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class PaymentViewModel(
    private val paymentSheet: PaymentSheet
) : ViewModel() {

    private val repository = PaymentRepository(
        PaymentApi(KtorClientProvider.client)
    )

    // ✅ SAFE state (no lateinit)
    private var orderId: String? = null

    fun startPayment() {
        val generatedOrderId = "order_${System.currentTimeMillis()}"
        orderId = generatedOrderId

        viewModelScope.launch {
            val clientSecret = repository.createPayment(generatedOrderId)

            paymentSheet.presentWithPaymentIntent(
                clientSecret,
                PaymentSheet.Configuration(
                    merchantDisplayName = "Stripe Test App",
                    googlePay = PaymentSheet.GooglePayConfiguration(
                        environment = PaymentSheet.GooglePayConfiguration.Environment.Test,
                        countryCode = "US",
                        currencyCode = "USD"
                    )
                )
            )
        }
    }

    fun checkPaymentStatus(onSuccess: () -> Unit) {
        val currentOrderId = orderId
            ?: return // 🔒 prevents crash if called too early

        viewModelScope.launch {
            repeat(5) {
                val status = repository.getPaymentStatus(currentOrderId)
                if (status == "SUCCEEDED") {
                    onSuccess()
                    return@launch
                }
                delay(2000)
            }
        }
    }
}
