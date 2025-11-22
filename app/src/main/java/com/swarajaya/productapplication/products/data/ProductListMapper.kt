package com.swarajaya.productapplication.products.data

import com.swarajaya.productapplication.products.data.dto.ProductDto
import com.swarajaya.productapplication.products.data.dto.ProductListDto
import com.swarajaya.productapplication.products.domain.model.Product
import com.swarajaya.productapplication.products.domain.model.ProductList

fun ProductListDto.mapProductListDtoToDomain(): ProductList {
    return (
            ProductList(
                productsList = this.productsList?.map { it.mapProductDtoToDomain() }
            )
            )
}

fun ProductDto.mapProductDtoToDomain(): Product {
    return Product(
        id = this.id,
        title = this.title,
        images = this.images,
        price = this.price,
        discountPercentage = this.discountPercentage,
        rating = this.rating,
        description = this.description,
        category = this.category,
        stock = this.stock,
        tags = this.tags
    )
}