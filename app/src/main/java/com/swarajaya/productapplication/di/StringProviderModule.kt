package com.swarajaya.productapplication.di

import com.swarajaya.productapplication.core.data.StringProviderImpl
import com.swarajaya.productapplication.core.domain.StringProvider
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class StringProviderModule {

    @Binds
    @Singleton
    abstract fun bindStringProvider(
        impl: StringProviderImpl
    ): StringProvider
}
