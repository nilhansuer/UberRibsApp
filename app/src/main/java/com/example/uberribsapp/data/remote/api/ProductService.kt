package com.example.uberribsapp.data.remote.api

import com.example.uberribsapp.data.remote.model.ProductResponseModel
import retrofit2.http.GET

interface ProductService {
    @GET("products")
    suspend fun getProducts(): ProductResponseModel
}