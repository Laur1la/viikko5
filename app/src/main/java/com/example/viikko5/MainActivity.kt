package com.example.viikko5

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.viikko5.UserInterface.WeatherScreen
import com.example.viikko5.ViewModel.WeatherViewModel
import com.example.viikko5.ViewModel.WeatherViewModelFactory
import java.util.Properties

class MainActivity : ComponentActivity() {

    // Reads API key from assets/local.properties
    private fun getApiKey(): String {
        val properties = Properties()
        assets.open("local.properties").use { properties.load(it) }
        return properties.getProperty("OPEN_WEATHER_API_KEY")
            ?: throw IllegalStateException("API key not found in local.properties")
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val apiKey = getApiKey()

        setContent {
            // Use ViewModel factory to pass API key
            val weatherViewModel: WeatherViewModel = viewModel(
                factory = WeatherViewModelFactory(apiKey)
            )

            WeatherScreen(viewModel = weatherViewModel)
        }
    }
}
