package com.swarajaya.productapplication.products.domain.model

data class ProductList(
    val productsList: List<Product>?
)


data class Product(
    val id: Int?,
    val title: String?,
    val images: List<String>?,
    val price: Float?,
    val discountPercentage: Float?,
    val rating: Float?,
    val description: String?,
    val category: String?,
    val stock: Int?,
    val tags: List<String>?,
)