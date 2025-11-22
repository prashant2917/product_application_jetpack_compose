package com.swarajaya.productapplication.di

import com.swarajaya.productapplication.auth.data.repository.AuthRepositoryImpl
import com.swarajaya.productapplication.auth.domain.repository.AuthRepository
import com.swarajaya.productapplication.products.data.repository.ProductRepositoryImpl
import com.swarajaya.productapplication.products.domain.repository.ProductRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindProductRepository(productRepositoryImpl: ProductRepositoryImpl): ProductRepository

    @Binds
    abstract fun bindAuthRepository(authRepositoryImpl: AuthRepositoryImpl): AuthRepository

}