package com.example.weatherapp.data.mapper

import com.example.weatherapp.data.remote.dto.WeatherResponse
import com.example.weatherapp.domain.model.CurrentWeather
import com.example.weatherapp.domain.model.DailyWeather
import com.example.weatherapp.domain.model.HourlyWeather
import com.example.weatherapp.domain.model.WeatherInfo
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun WeatherResponse.toWeatherInfo(cityName: String): WeatherInfo {
    return WeatherInfo(
        cityName = cityName,
        current = current.let {
            CurrentWeather(
                temperature = it.temp,
                feelsLike = it.feelsLike,
                humidity = it.humidity,
                windSpeed = it.windSpeed,
                condition = it.weatherDescription.firstOrNull()?.main ?: "Unknown",
                icon = it.weatherDescription.firstOrNull()?.icon ?: ""
            )
        },
        hourly = hourly.map {
            HourlyWeather(
                time = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date(it.timestamp * 1000)),
                temperature = it.temp,
                icon = it.weatherDescription.firstOrNull()?.icon ?: ""
            )
        },
        daily = daily.map {
            DailyWeather(
                day = SimpleDateFormat("EEEE", Locale.getDefault()).format(Date(it.timestamp * 1000)),
                minTemp = it.temp.min,
                maxTemp = it.temp.max,
                icon = it.weatherDescription.firstOrNull()?.icon ?: ""
            )
        }
    )
}