package br.com.erolkss.weatherapp

import android.os.Bundle
import android.util.Log
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {
    companion object {
        private const val TAG = "MainActivity"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        fetchWeatherData()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun fetchWeatherData() {
        val retrofit = Retrofit.Builder()
            .addConverterFactory(GsonConverterFactory.create())
            .baseUrl("https://api.openweathermap.org/data/2.5/")
            .build().create(ApiInterface::class.java)

        val response =
            retrofit.getWeatherData("jaipur", "02b6e5ff87e76060152a557d8141ea58", "metric")
        response.enqueue(object : Callback<WeatherApp> {
            override fun onResponse(
                call: Call<WeatherApp?>,
                response: Response<WeatherApp?>
            ) {
                val responsebody = response.body()
                if (response.isSuccessful && responsebody != null) {
                    val temperature = responsebody.main.temp.toString()
                    Log.d(TAG, "onResponse: $temperature")
                }
            }

            override fun onFailure(
                call: Call<WeatherApp?>,
                t: Throwable
            ) {
                TODO("Not yet implemented")
            }
        })
    }
}