package com.example.weatherapp.domain.repository

import com.example.weatherapp.domain.model.WeatherInfo
import com.example.weatherapp.util.Resource

interface WeatherRepository {
    suspend fun getWeatherData(lat: Double, lon: Double): Resource<WeatherInfo>
    suspend fun getLatLonByCity(cityName: String): Resource<Pair<Double, Double>>
}