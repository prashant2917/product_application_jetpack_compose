package com.swarajaya.productapplication.products.domain

import com.swarajaya.productapplication.core.presentation.ResultEvent
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetProductByIdUseCase @Inject constructor(
    private val productRepository: ProductRepository
) {
    // The 'invoke' operator allows you to call the class instance as if it were a function.
    // e.g., getProductByIdUseCase(productId = 1)
    operator fun invoke(productId: Int): Flow<ResultEvent<Product>> {
        return productRepository.getProductById(productId)
    }
}