package com.example.weatherapp.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.weatherapp.ui.components.*

@Composable
fun WeatherScreen(
    viewModel: WeatherViewModel
) {
    val state by viewModel.state.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    colors = listOf(
                        MaterialTheme.colorScheme.primaryContainer,
                        MaterialTheme.colorScheme.surface
                    )
                )
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            SearchBar(
                onSearch = { cityName ->
                    viewModel.searchCity(cityName)
                }
            )

            if (state.isLoading) {
                ShimmerLoading()
            } else {
                state.weatherInfo?.let { data ->
                    CurrentWeatherCard(weatherInfo = data)
                    Spacer(modifier = Modifier.height(16.dp))
                    HourlyForecast(hourlyWeather = data.hourly)
                    Spacer(modifier = Modifier.height(16.dp))
                    DailyForecast(dailyWeather = data.daily)
                    Spacer(modifier = Modifier.height(32.dp))
                }
            }
        }

        state.error?.let { error ->
            Text(
                text = error,
                color = Color.Red,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .align(Alignment.Center)
                    .padding(16.dp)
            )
        }
    }
}