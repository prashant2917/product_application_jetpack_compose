package com.swarajaya.productapplication.products.data.dto

import kotlinx.serialization.ExperimentalSerializationApi
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlinx.serialization.json.JsonIgnoreUnknownKeys

@Serializable
@OptIn(ExperimentalSerializationApi::class)
@JsonIgnoreUnknownKeys
data class ProductListDto(
    @SerialName("products")
    val productsList : List<ProductDto>?
)

@OptIn(ExperimentalSerializationApi::class)
@Serializable
@JsonIgnoreUnknownKeys
data class ProductDto(
    @SerialName("id")
    val id: Int?,
    @SerialName("title")
    val title: String?,
    @SerialName("images")
    val images: List<String>?,
    @SerialName("price")
    val price: Float?,
    @SerialName("discountPercentage")
    val discountPercentage: Float?,
    @SerialName("rating")
    val rating: Float?,
    @SerialName("description")
    val description: String?,
    @SerialName("category")
    val category: String?,
    @SerialName("stock")
    val stock: Int?,
    @SerialName("tags")
    val tags: List<String>?,

    @SerialName("brand")
    val brand : String? = null,
    @SerialName("sku")
    val sku : String?

)