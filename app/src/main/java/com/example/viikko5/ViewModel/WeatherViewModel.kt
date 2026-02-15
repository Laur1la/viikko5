package com.example.viikko5.ViewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.mutableStateOf
import com.example.viikko5.data.remote.RetrofitInstance
import android.util.Log
import kotlinx.coroutines.launch

class WeatherViewModel(private val apiKey: String) : ViewModel() {

    data class UiState(
        val city: String = "",
        val temperature: String = "",
        val description: String = "",
        val isLoading: Boolean = false,
        val error: String? = null
    )

    var uiState = mutableStateOf(UiState())
        private set

    fun onCityChange(newCity: String) {
        uiState.value = uiState.value.copy(city = newCity)
    }

    fun fetchWeather() {
        val cityName = uiState.value.city.trim()
        if (cityName.isEmpty()) {
            uiState.value = uiState.value.copy(error = "Please enter a city")
            return
        }

        viewModelScope.launch {
            uiState.value = uiState.value.copy(isLoading = true, error = null)
            try {
                val response = RetrofitInstance.api.getWeather(
                    city = cityName,
                    apiKey = apiKey
                )

                if (response.isSuccessful) {
                    val data = response.body()
                    val temp = data?.main?.temp?.toString() ?: "N/A"
                    val description = data?.weather?.firstOrNull()?.description ?: "N/A"

                    uiState.value = uiState.value.copy(
                        temperature = "$temp °C",
                        description = description,
                        isLoading = false,
                        error = null
                    )

                } else {
                    val code = response.code()
                    val message = response.message()
                    Log.e("WeatherVM", "API error $code: $message")
                    uiState.value = uiState.value.copy(
                        isLoading = false,
                        error = "City not found or API error ($code)"
                    )
                }

            } catch (e: Exception) {
                Log.e("WeatherVM", "Network error", e)
                uiState.value = uiState.value.copy(
                    isLoading = false,
                    error = "Network error: ${e.localizedMessage ?: "Unknown"}"
                )
            }
        }
    }
}
