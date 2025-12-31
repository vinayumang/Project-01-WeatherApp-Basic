package com.example.project01weatherapp.domain.repository

import com.example.project01weatherapp.domain.model.Weather

interface WeatherRepository {
    suspend fun getWeather(city: String): Result<Weather>
}