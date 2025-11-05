package com.nyamatsi.holdings.api

import com.example.nyamatsiholdings.models.ApiResponse
import com.example.nyamatsiholdings.models.Booking
import com.example.nyamatsiholdings.models.BookingResponse
import com.example.nyamatsiholdings.models.Service
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.*

interface ApiService {
    @GET("services/get_services.php")
    suspend fun getServices(): ApiResponse<Service>

    @POST("bookings/create_booking.php")
    suspend fun createBooking(@Body booking: Booking): BookingResponse
}

object ApiClient {
    private const val BASE_URL = "http://localhost/nyamatsi/api/" // Change to your actual URL

    val instance: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}