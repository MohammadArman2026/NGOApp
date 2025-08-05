package com.example.bastikipathsala.data

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {

    @POST("forms")
   suspend  fun postData(@Body postItem: postItem):Response<postItem>

}