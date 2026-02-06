package com.payment.paymentsystem

import android.app.Application
import com.stripe.android.PaymentConfiguration

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        PaymentConfiguration.init(
            this,
            "pk_test_51SxW1EFYQJppB6OcCIJ8LHJMDmAXFv4zLi4M2t4xieKL5b49nN9OeZBoNzpN8Guw0mJlhwasPSBKJcwBdwNlpX2a00ZQQQmXs8"
        )
    }
}
