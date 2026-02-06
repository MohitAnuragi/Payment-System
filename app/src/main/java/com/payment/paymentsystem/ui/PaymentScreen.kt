package com.payment.paymentsystem.ui

import androidx.activity.ComponentActivity
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import com.payment.paymentsystem.viewModel.PaymentViewModel
import com.stripe.android.paymentsheet.*

@Composable
fun PaymentScreen(paymentSheet: PaymentSheet) {

    val activity = LocalContext.current as ComponentActivity

    // 1️⃣ Create PaymentSheet
//    val paymentSheet = remember {
//        PaymentSheet(activity) { result ->
//            when (result) {
//                is PaymentSheetResult.Completed -> {
//                    println("Payment completed (UI only)")
//                }
//                is PaymentSheetResult.Canceled -> {
//                    println("Payment canceled")
//                }
//                is PaymentSheetResult.Failed -> {
//                    println("Payment failed: ${result.error.message}")
//                }
//            }
//        }
//    }

    // 2️⃣ Create ViewModel (simple manual DI)
    val viewModel = remember {
        PaymentViewModel(paymentSheet)
    }

    // 3️⃣ UI
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(onClick = {
            viewModel.startPayment() // ✅ ONLY THIS
        }) {
            Text("Pay Now")
        }
    }
}
