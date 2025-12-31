package com.example.project01weatherapp.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.project01weatherapp.domain.usecase.GetWeatherUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val getWeatherUseCase: GetWeatherUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Idle)
    val uiState: StateFlow<WeatherUiState> = _uiState

    fun searchWeather(city: String) {
        viewModelScope.launch {
            _uiState.value = WeatherUiState.Loading

            val result = getWeatherUseCase(city)

            _uiState.value = result.fold(
                onSuccess = { weather -> WeatherUiState.Success(weather) },
                onFailure = { error -> WeatherUiState.Error(error.message ?: "Unknown error") }
            )
        }
    }
}

