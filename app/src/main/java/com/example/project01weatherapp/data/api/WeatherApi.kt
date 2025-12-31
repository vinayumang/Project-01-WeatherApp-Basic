package com.example.project01weatherapp.data.api

import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {
    @GET("weather")
    suspend fun getWeather(
        @Query("q") city: String,
        @Query("appid") apiKey: String = "2a507424bfbdb2cbeb40f96df476cacc",
        @Query("units") units: String = "metric"
    ): WeatherApiResponse
}
