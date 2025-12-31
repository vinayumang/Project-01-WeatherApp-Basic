package com.example.project01weatherapp.data.api
import com.google.gson.annotations.SerializedName
data class WeatherApiResponse(
    @SerializedName("name")
    val city: String,

    @SerializedName("main")
    val main: MainInfo,

    @SerializedName("weather")
    val weather: List<WeatherInfo>,

    @SerializedName("wind")
    val wind: WindInfo
)

data class MainInfo(
    @SerializedName("temp")
    val temperature: Double,

    @SerializedName("humidity")
    val humidity: Int
)

data class WeatherInfo(
    @SerializedName("description")
    val description: String
)

data class WindInfo(
    @SerializedName("speed")
    val speed: Double
)