package com.example.weatherapp.weather_data_model

data class AirQuality(
    val co: Double,
    var gb_defra_index: Int,
    val no2: Double,
    val o3: Double,
    val pm10: Double,
    val pm2_5: Double,
    val so2: Double,
    var us_epa_index: Int
)