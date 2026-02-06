package dto

import kotlinx.serialization.Serializable

@Serializable
data class CreatePaymentResponse(val clientSecret: String)
