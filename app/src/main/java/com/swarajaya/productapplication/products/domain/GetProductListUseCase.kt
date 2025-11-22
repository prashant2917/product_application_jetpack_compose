package com.swarajaya.productapplication.products.domain

import com.swarajaya.productapplication.core.presentation.ResultEvent
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetProductListUseCase @Inject constructor(val productRepository: ProductRepository) {

    suspend operator fun invoke(): Flow<ResultEvent<ProductList>> {
        return productRepository.getProductList()

    }
}