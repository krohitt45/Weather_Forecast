package com.example.weatherapp.domain.model

data class WeatherInfo(
    val cityName: String,
    val current: CurrentWeather,
    val hourly: List<HourlyWeather>,
    val daily: List<DailyWeather>
)

data class CurrentWeather(
    val temperature: Double,
    val feelsLike: Double,
    val humidity: Int,
    val windSpeed: Double,
    val condition: String,
    val icon: String
)

data class HourlyWeather(
    val time: String,
    val temperature: Double,
    val icon: String
)

data class DailyWeather(
    val day: String,
    val minTemp: Double,
    val maxTemp: Double,
    val icon: String
)