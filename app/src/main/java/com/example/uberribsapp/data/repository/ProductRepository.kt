package com.example.uberribsapp.data.repository

import com.example.uberribsapp.data.dao.ProductDao
import com.example.uberribsapp.data.entity.ProductEntity
import com.example.uberribsapp.data.remote.api.RetrofitInstance

class ProductRepository(
    private val productDao: ProductDao
) {
    suspend fun getProducts(): List<ProductEntity> {
        val products = try {
            val response = RetrofitInstance.api.getProducts()
            val productEntities = response.products.map {
                ProductEntity(it.id, it.title, it.description, it.price, it.thumbnail)
            }
            productDao.insertProducts(productEntities)
            productEntities
        } catch (e: Exception) {
            productDao.getAllProducts()
        }
        return products
    }
}