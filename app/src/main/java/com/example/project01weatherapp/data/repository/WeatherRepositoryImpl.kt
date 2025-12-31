package com.example.project01weatherapp.data.repository

import com.example.project01weatherapp.data.api.WeatherApi
import com.example.project01weatherapp.data.api.WeatherMapper
import com.example.project01weatherapp.domain.model.Weather
import com.example.project01weatherapp.domain.repository.WeatherRepository
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(
    private val weatherApi: WeatherApi,
    private val mapper: WeatherMapper
) : WeatherRepository {

    override suspend fun getWeather(city: String): Result<Weather> {
        return try {
            val response = weatherApi.getWeather(city)
            val weather = mapper.mapToDomain(response)
            Result.success(weather)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}