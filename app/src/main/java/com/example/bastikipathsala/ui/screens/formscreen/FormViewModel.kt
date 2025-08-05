package com.example.bastikipathsala.ui.screens.formscreen

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.bastikipathsala.data.ApiService
import com.example.bastikipathsala.data.postItem
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

    class FormViewModel : ViewModel() {

        private val retrofit = Retrofit.Builder()
            .baseUrl("https://65f9c71bb123abc.mockapi.io/") // Your MockAPI base URL
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        private val api = retrofit.create(ApiService::class.java)

        fun sendFormData(postItem: postItem) {
            viewModelScope.launch {
                try {
                    val response = api.postData(postItem)
                    // Handle response
                    Log.d("FormVM", "Posted: $response")
                } catch (e: Exception) {
                    Log.e("FormVM", "Error: ${e.message}")
                }
            }
        }
    }
