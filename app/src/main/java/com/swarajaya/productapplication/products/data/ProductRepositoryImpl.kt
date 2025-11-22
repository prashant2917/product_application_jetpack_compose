package com.swarajaya.productapplication.products.data

import androidx.compose.ui.semantics.error
import com.swarajaya.productapplication.core.presentation.ResultEvent
import com.swarajaya.productapplication.network.ProductApiService
import com.swarajaya.productapplication.products.domain.Product
import com.swarajaya.productapplication.products.domain.ProductList
import com.swarajaya.productapplication.products.domain.ProductRepository
import com.swarajaya.productapplication.utils.AppLogger
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(private val productApiService: ProductApiService): ProductRepository {
    override suspend fun getProductList(): Flow<ResultEvent<ProductList>> {
        return flow {

            emit(ResultEvent.Loading)
            try {

                val productListDto = productApiService.getProductList()
                emit(ResultEvent.Success(productListDto.mapProductListDtoToDomain()))
            }
            catch (exception: HttpException) {
                ResultEvent.Error(exception.message.toString())
            } catch (ioException: IOException) {
                // Handle network errors (e.g., no internet connection)
                emit(ResultEvent.Error(ioException.message.toString()))
            } catch (exception: Exception) {
                // Handle other unexpected errors
               emit(ResultEvent.Error(exception.message.toString()))

            }
        }

    }

    override fun getProductById(productId: Int): Flow<ResultEvent<Product>> = flow {
        // Emit Loading state first
        emit(ResultEvent.Loading)
        try {
            // Make the network call
            val productDto = productApiService.getProductById(productId)
            // Emit Success state with the fetched product
            emit(ResultEvent.Success(productDto.mapProductDtoToDomain()))
        } catch (e: Exception) {
            // Handle any errors
            AppLogger.error(message = "getProductById for id $productId failed: ${e.message}")
            emit(ResultEvent.Error(e.message ?: "An unknown error occurred"))
        }
    }
}