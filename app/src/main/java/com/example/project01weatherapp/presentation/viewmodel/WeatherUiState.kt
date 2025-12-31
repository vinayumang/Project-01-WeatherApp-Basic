package com.example.project01weatherapp.presentation.viewmodel

import com.example.project01weatherapp.domain.model.Weather

sealed class WeatherUiState {
    object Idle : WeatherUiState()
    object Loading : WeatherUiState()
    data class Success(val weather: Weather) : WeatherUiState()
    data class Error(val message: String) : WeatherUiState()
}