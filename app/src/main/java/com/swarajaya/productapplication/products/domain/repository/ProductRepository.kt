package com.swarajaya.productapplication.products.domain.repository

import com.swarajaya.productapplication.core.presentation.ResultEvent
import com.swarajaya.productapplication.products.domain.model.Product
import com.swarajaya.productapplication.products.domain.model.ProductList
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    suspend fun getProductList(): Flow<ResultEvent<ProductList>>
    fun getProductById(productId: Int): Flow<ResultEvent<Product>>
}