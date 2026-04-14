package com.example.weatherapp.data.remote.dto

import com.squareup.moshi.Json

data class WeatherResponse(
    @Json(name = "current") val current: CurrentWeatherDto,
    @Json(name = "hourly") val hourly: List<HourlyWeatherDto>,
    @Json(name = "daily") val daily: List<DailyWeatherDto>
)

data class CurrentWeatherDto(
    @Json(name = "dt") val timestamp: Long,
    @Json(name = "temp") val temp: Double,
    @Json(name = "feels_like") val feelsLike: Double,
    @Json(name = "humidity") val humidity: Int,
    @Json(name = "wind_speed") val windSpeed: Double,
    @Json(name = "weather") val weatherDescription: List<WeatherDescriptionDto>
)

data class HourlyWeatherDto(
    @Json(name = "dt") val timestamp: Long,
    @Json(name = "temp") val temp: Double,
    @Json(name = "weather") val weatherDescription: List<WeatherDescriptionDto>
)

data class DailyWeatherDto(
    @Json(name = "dt") val timestamp: Long,
    @Json(name = "temp") val temp: TempDto,
    @Json(name = "weather") val weatherDescription: List<WeatherDescriptionDto>
)

data class TempDto(
    @Json(name = "min") val min: Double,
    @Json(name = "max") val max: Double
)

data class WeatherDescriptionDto(
    @Json(name = "main") val main: String,
    @Json(name = "description") val description: String,
    @Json(name = "icon") val icon: String
)

data class GeocodingResponse(
    @Json(name = "name") val name: String,
    @Json(name = "lat") val lat: Double,
    @Json(name = "lon") val lon: Double,
    @Json(name = "country") val country: String
)