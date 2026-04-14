package com.example.weatherapp.data.repository

import com.example.weatherapp.data.mapper.toWeatherInfo
import com.example.weatherapp.data.remote.WeatherApi
import com.example.weatherapp.domain.model.WeatherInfo
import com.example.weatherapp.domain.repository.WeatherRepository
import com.example.weatherapp.util.Resource
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(
    private val api: WeatherApi
) : WeatherRepository {

    private val apiKey = "YOUR_API_KEY" // Replace with actual key or fetch from BuildKonfig/BuildConfig

    override suspend fun getWeatherData(lat: Double, lon: Double): Resource<WeatherInfo> {
        return try {
            val response = api.getWeatherData(lat = lat, lon = lon, apiKey = apiKey)
            // Note: In a real app, you'd get the city name from Geocoding API or pass it here.
            // For simplicity, we use "Current Location" if not searching by city.
            Resource.Success(response.toWeatherInfo("Current Location"))
        } catch (e: Exception) {
            Resource.Error(e.message ?: "An unknown error occurred")
        }
    }

    override suspend fun getLatLonByCity(cityName: String): Resource<Pair<Double, Double>> {
        return try {
            val response = api.getLatLonByCity(cityName = cityName, apiKey = apiKey)
            val result = response.firstOrNull()
            if (result != null) {
                Resource.Success(Pair(result.lat, result.lon))
            } else {
                Resource.Error("City not found")
            }
        } catch (e: Exception) {
            Resource.Error(e.message ?: "An unknown error occurred")
        }
    }
}