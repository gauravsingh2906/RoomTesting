package com.google.codelab.roomtesting.di

import android.app.Application
import android.content.Context
import androidx.room.Room
import com.google.codelab.roomtesting.data.local.ShoppingItemDatabase
import com.google.codelab.roomtesting.data.remote.ApiInterface
import com.google.codelab.roomtesting.data.remote.utils.Constant.BASE_URL
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideShoppingItemDatabase(
        @ApplicationContext context: Context
    ) = Room.databaseBuilder(context, ShoppingItemDatabase::class.java,"Shopping_Item").build()


    @Provides
    @Singleton
    fun provideShoppingDao(
        database: ShoppingItemDatabase
    ) = database.shoppingDao()


    @Provides
    @Singleton
    fun provideUnsplashApiService() : ApiInterface {
        val contentType = "application/json".toMediaType()

        val json = Json{ ignoreUnknownKeys=true }

        val retrofit = Retrofit.Builder()
            .addConverterFactory(GsonConverterFactory.create())
            .baseUrl(BASE_URL)
            .build()

        return retrofit.create(ApiInterface::class.java)
    }





}