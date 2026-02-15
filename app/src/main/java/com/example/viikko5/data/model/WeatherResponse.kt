package com.example.viikko5.data.model

data class WeatherResponse(
    val weather: List<Weather>?, // nullable in case API returns error
    val main: Main?              // nullable in case API returns error
)

data class Weather(
    val description: String?     // nullable
)

data class Main(
    val temp: Double?            // nullable, OpenWeather returns double
)
