package com.swarajaya.productapplication.network.domain

import com.swarajaya.productapplication.auth.data.dto.LoginRequestDto
import com.swarajaya.productapplication.auth.data.dto.LoginResponseDto
import com.swarajaya.productapplication.network.data.NetworkConstants
import com.swarajaya.productapplication.products.data.dto.ProductDto
import com.swarajaya.productapplication.products.data.dto.ProductListDto
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface ProductApiService {

    @GET(NetworkConstants.ApiConstants.PRODUCT_LIST)
    suspend fun getProductList(): ProductListDto

    @GET(NetworkConstants.ApiConstants.GET_PRODUCT_BY_ID)
    suspend fun getProductById(@Path("id") id: Int): ProductDto

    @POST(NetworkConstants.ApiConstants.LOGIN)
    suspend fun login(@Body loginRequest: LoginRequestDto): LoginResponseDto
}