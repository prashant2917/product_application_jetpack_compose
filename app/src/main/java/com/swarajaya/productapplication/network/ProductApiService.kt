package com.swarajaya.productapplication.network


import com.swarajaya.productapplication.core.data.ApiResponse
import com.swarajaya.productapplication.products.data.dto.ProductDto
import com.swarajaya.productapplication.products.data.dto.ProductListDto
import retrofit2.http.GET
import retrofit2.http.Path

interface ProductApiService {

    @GET(NetworkConstants.ApiConstants.PRODUCT_LIST)
    //suspend fun getProductList(): ApiResponse<ProductListDto>
    suspend fun getProductList(): ProductListDto

    @GET(NetworkConstants.ApiConstants.GET_PRODUCT_BY_ID)
    suspend fun getProductById(@Path("id") id: Int): ProductDto
}

