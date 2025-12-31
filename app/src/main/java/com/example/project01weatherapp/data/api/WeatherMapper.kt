package com.example.project01weatherapp.data.api

import com.example.project01weatherapp.domain.model.Weather
import javax.inject.Inject

class WeatherMapper @Inject constructor() {
    fun mapToDomain(response: WeatherApiResponse): Weather {
        return Weather(
            city = response.city,
            temperature = response.main.temperature,
            description = response.weather.firstOrNull()?.description ?: "Unknown",
            humidity = response.main.humidity,
            windSpeed = response.wind.speed
        )
    }
}