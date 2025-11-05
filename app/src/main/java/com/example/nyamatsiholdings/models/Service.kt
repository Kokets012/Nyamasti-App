package com.example.nyamatsiholdings.models

data class Service(
    val service_id: Int,
    val name: String,
    val description: String,
    val price: Double,
    val category: String,
    val duration_hours: Int
)
