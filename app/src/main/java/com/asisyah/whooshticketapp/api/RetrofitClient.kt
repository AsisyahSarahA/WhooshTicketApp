package com.asisyah.whooshticketapp.api

import okhttp3.Interceptor
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    /**
     * PENTING: 
     * - Jika pakai EMULATOR: Gunakan "http://10.0.2.2:8000/api/"
     * - Jika pakai HP FISIK: Gunakan IP Laptop Anda, misal "http://192.168.1.10:8000/api/"
     * Pastikan menjalankan backend dengan: php artisan serve --host 0.0.0.0
     */
    private const val BASE_URL = "http://192.168.14.165:8000/api/"

    private var authToken: String = ""

    fun setToken(token: String) {
        authToken = token
    }

    private val authInterceptor = Interceptor { chain ->
        val request = chain.request().newBuilder()
        if (authToken.isNotEmpty()) {
            request.addHeader("Authorization", "Bearer $authToken")
        }
        chain.proceed(request.build())
    }

    private val logger = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(authInterceptor)
        .addInterceptor(logger)
        .build()

    val instance: ApiService by lazy {
        val retrofit = Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .client(okHttpClient)
            .build()
        retrofit.create(ApiService::class.java)
    }
}
