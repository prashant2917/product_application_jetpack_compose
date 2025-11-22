package com.swarajaya.productapplication.products.data.repository

import com.swarajaya.productapplication.core.data.ApiErrorException
import com.swarajaya.productapplication.core.domain.StringProvider
import com.swarajaya.productapplication.core.presentation.ResultEvent
import com.swarajaya.productapplication.network.domain.ProductApiService
import com.swarajaya.productapplication.products.data.mapProductDtoToDomain
import com.swarajaya.productapplication.products.data.mapProductListDtoToDomain
import com.swarajaya.productapplication.products.domain.model.Product
import com.swarajaya.productapplication.products.domain.model.ProductList
import com.swarajaya.productapplication.products.domain.repository.ProductRepository
import com.swarajaya.productapplication.utils.AppLogger
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val productApiService: ProductApiService,
    private val stringProvider: StringProvider
) :
    ProductRepository {
    override suspend fun getProductList(): Flow<ResultEvent<ProductList>> {
        return flow {

            emit(ResultEvent.Loading)
            try {

                val productListDto = productApiService.getProductList()
                emit(ResultEvent.Success(productListDto.mapProductListDtoToDomain()))
            } catch (httpException: HttpException) {
                emit(
                    ResultEvent.Error(
                        ApiErrorException.getErrorMessage(
                            stringProvider,
                            httpException
                        )
                    )
                )
            } catch (ioException: IOException) {
                // Handle network errors (e.g., no internet connection)
                emit(
                    ResultEvent.Error(
                        ApiErrorException.getErrorMessage(
                            stringProvider,
                            ioException
                        )
                    )
                )
            } catch (exception: Exception) {
                AppLogger.error(message = "Login failed: ${exception.message}")
                emit(
                    ResultEvent.Error(
                        ApiErrorException.getErrorMessage(
                            stringProvider,
                            exception
                        )
                    )
                )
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
        } catch (httpException: HttpException) {
            emit(
                ResultEvent.Error(
                    ApiErrorException.getErrorMessage(
                        stringProvider,
                        httpException
                    )
                )
            )
        } catch (ioException: IOException) {
            // Handle network errors (e.g., no internet connection)
            emit(ResultEvent.Error(ApiErrorException.getErrorMessage(stringProvider, ioException)))
        } catch (exception: Exception) {
            AppLogger.error(message = "Login failed: ${exception.message}")
            emit(ResultEvent.Error(ApiErrorException.getErrorMessage(stringProvider, exception)))
        }
    }
}