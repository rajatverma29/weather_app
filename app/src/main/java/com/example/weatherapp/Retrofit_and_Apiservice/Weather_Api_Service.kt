package com.example.weatherapp.Retrofit_and_Apiservice

import com.example.weatherapp.weather_data_model.weatherdata
import retrofit2.http.GET
import retrofit2.http.Query

interface Weather_Api_Service {

    @GET("current.json")
    suspend fun getWeatherdata(
        @Query("key") apikey: String,
        @Query("q") coordinates: String,
        @Query("aqi") aqi: String = "yes"
        ) : weatherdata




}