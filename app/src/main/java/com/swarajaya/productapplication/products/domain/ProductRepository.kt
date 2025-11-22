package com.swarajaya.productapplication.products.domain

import com.swarajaya.productapplication.core.presentation.ResultEvent
import kotlinx.coroutines.flow.Flow

interface ProductRepository {
    suspend fun getProductList() : Flow<ResultEvent<ProductList>>
    fun getProductById(productId: Int): Flow<ResultEvent<Product>>
}