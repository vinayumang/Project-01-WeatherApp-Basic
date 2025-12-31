package com.example.project01weatherapp.domain.usecase

import com.example.project01weatherapp.domain.model.Weather
import com.example.project01weatherapp.domain.repository.WeatherRepository
import javax.inject.Inject

class GetWeatherUseCase @Inject constructor(
    private val weatherRepository: WeatherRepository
) {
    suspend operator fun invoke(city: String): Result<Weather> {
        return weatherRepository.getWeather(city)
    }
}