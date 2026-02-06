package com.payment.paymentsystem

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.payment.paymentsystem.ui.PaymentScreen
import com.payment.paymentsystem.ui.theme.PaymentSystemTheme
import com.payment.paymentsystem.viewModel.PaymentViewModel
import com.stripe.android.paymentsheet.PaymentSheet
import com.stripe.android.paymentsheet.PaymentSheetResult

class MainActivity : ComponentActivity() {

    private lateinit var paymentSheet: PaymentSheet
    private lateinit var viewModel: PaymentViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // ✅ 1. Initialize PaymentSheet FIRST
        paymentSheet = PaymentSheet(this) { result ->
            when (result) {
                is PaymentSheetResult.Completed -> {
                    viewModel.checkPaymentStatus {
                        Log.d("Payment", "Payment succeeded")
                    }
                }
                is PaymentSheetResult.Failed -> {
                    Log.d("Payment", "Payment failed: ${result.error.message}")
                }
                is PaymentSheetResult.Canceled -> {
                    Log.d("Payment", "Payment canceled")
                }
            }
        }

        // ✅ 2. Now create ViewModel
        viewModel = PaymentViewModel(
            paymentSheet = paymentSheet
        )

        enableEdgeToEdge()

        setContent {
            PaymentSystemTheme {
                PaymentScreen(
                    paymentSheet = paymentSheet
                )
            }
        }
    }
}
