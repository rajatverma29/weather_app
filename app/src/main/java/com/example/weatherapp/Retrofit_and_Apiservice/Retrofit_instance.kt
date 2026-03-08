package com.example.weatherapp.Retrofit_and_Apiservice

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlin.getValue

object Retrofit_instance {

    val base_url= "https://api.weatherapi.com/v1/"



    val weatherapi: Weather_Api_Service by lazy {
        Retrofit.Builder()
            .baseUrl(base_url)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(Weather_Api_Service::class.java)
    }

}