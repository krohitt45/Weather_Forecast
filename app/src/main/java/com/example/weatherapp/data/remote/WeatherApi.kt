package com.example.weatherapp.data.remote

import com.example.weatherapp.data.remote.dto.GeocodingResponse
import com.example.weatherapp.data.remote.dto.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface WeatherApi {
    @GET("data/2.5/onecall")
    suspend fun getWeatherData(
        @Query("lat") lat: Double,
        @Query("lon") lon: Double,
        @Query("appid") apiKey: String,
        @Query("units") units: String = "metric",
        @Query("exclude") exclude: String = "minutely,alerts"
    ): WeatherResponse

    @GET("geo/1.0/direct")
    suspend fun getLatLonByCity(
        @Query("q") cityName: String,
        @Query("limit") limit: Int = 1,
        @Query("appid") apiKey: String
    ): List<GeocodingResponse>

    companion object {
        const val BASE_URL = "https://api.openweathermap.org/"
    }
}