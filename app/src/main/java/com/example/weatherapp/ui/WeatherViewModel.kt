package com.example.weatherapp.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.domain.repository.WeatherRepository
import com.example.weatherapp.util.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherViewModel @Inject constructor(
    private val repository: WeatherRepository
) : ViewModel() {

    private val _state = MutableStateFlow(WeatherState())
    val state: StateFlow<WeatherState> = _state.asStateFlow()

    init {
        // Default location (e.g., London)
        loadWeatherInfo(51.5074, -0.1278)
    }

    fun loadWeatherInfo(lat: Double, lon: Double) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            when (val result = repository.getWeatherData(lat, lon)) {
                is Resource.Success -> {
                    _state.update { it.copy(weatherInfo = result.data, isLoading = false) }
                }
                is Resource.Error -> {
                    _state.update { it.copy(weatherInfo = null, isLoading = false, error = result.message) }
                }
                else -> Unit
            }
        }
    }

    fun searchCity(cityName: String) {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, error = null) }
            when (val result = repository.getLatLonByCity(cityName)) {
                is Resource.Success -> {
                    result.data?.let { (lat, lon) ->
                        loadWeatherInfo(lat, lon)
                    }
                }
                is Resource.Error -> {
                    _state.update { it.copy(isLoading = false, error = result.message) }
                }
                else -> Unit
            }
        }
    }
}