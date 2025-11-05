package com.example.nyamatsiholdings.models

data class ApiResponse<T>(
    val success: Boolean,
    val data: List<T>? = null,
    val message: String? = null
)