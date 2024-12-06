package com.example.uberribsapp.data.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.uberribsapp.data.entity.ProductEntity

@Dao
interface ProductDao {
    @Query("SELECT * FROM products")
    suspend fun getAllProducts(): List<ProductEntity>

    @Insert
    suspend fun insertProducts(products: List<ProductEntity>): List<Long>
}

