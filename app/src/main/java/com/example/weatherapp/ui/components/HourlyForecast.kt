package com.example.weatherapp.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.weatherapp.domain.model.HourlyWeather
import kotlin.math.roundToInt

@Composable
fun HourlyForecast(
    hourlyWeather: List<HourlyWeather>,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        Text(
            text = "Today",
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )
        Spacer(modifier = Modifier.height(16.dp))
        LazyRow(contentPadding = PaddingValues(horizontal = 8.dp)) {
            items(hourlyWeather) { data ->
                HourlyItem(data)
            }
        }
    }
}

@Composable
fun HourlyItem(data: HourlyWeather) {
    Column(
        modifier = Modifier
            .padding(horizontal = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = data.time,
            color = Color.Gray,
            fontSize = 14.sp
        )
        AsyncImage(
            model = "https://openweathermap.org/img/wn/${data.icon}.png",
            contentDescription = null,
            modifier = Modifier.size(40.dp)
        )
        Text(
            text = "${data.temperature.roundToInt()}°",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )
    }
}