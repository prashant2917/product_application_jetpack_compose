package com.swarajaya.productapplication.products.domain.usecase

import com.swarajaya.productapplication.core.presentation.ResultEvent
import com.swarajaya.productapplication.products.domain.model.ProductList
import com.swarajaya.productapplication.products.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetProductListUseCase @Inject constructor(val productRepository: ProductRepository) {

    suspend operator fun invoke(): Flow<ResultEvent<ProductList>> {
        return productRepository.getProductList()

    }
}