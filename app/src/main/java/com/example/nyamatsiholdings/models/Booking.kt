package com.example.nyamatsiholdings.models

data class Booking(
    val booking_id: Int? = null,
    val customer_name: String,
    val customer_email: String,
    val customer_phone: String,
    val service_id: Int,
    val booking_date: String,
    val address: String,
    val special_instructions: String? = null,
    val status: String = "pending"
)

data class BookingResponse(
    val success: Boolean,
    val message: String,
    val booking_id: Int? = null
)