package com.google.codelab.roomtesting.data.remote


import com.google.codelab.roomtesting.BuildConfig
import com.google.codelab.roomtesting.data.remote.dto.ImageResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiInterface {


    @GET("api/")
    fun searchImages(
       @Query( "q") searchQuery: String,
       @Query("key") apiKey: String = BuildConfig.API_KEY
    ): Result<ImageResponse>

}