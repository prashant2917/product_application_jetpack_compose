package com.swarajaya.productapplication.products.presentation.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.swarajaya.productapplication.R
import com.swarajaya.productapplication.core.domain.StringProvider
import com.swarajaya.productapplication.core.presentation.ResultEvent
import com.swarajaya.productapplication.products.domain.model.Product
import com.swarajaya.productapplication.products.domain.usecase.GetProductByIdUseCase
import com.swarajaya.productapplication.utils.AppConstants
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import javax.inject.Inject

@HiltViewModel
class ProductDetailsViewModel @Inject constructor(
    private val getProductByIdUseCase: GetProductByIdUseCase,
    private val stringProvider: StringProvider,
    savedStateHandle: SavedStateHandle // Hilt provides this to access navigation arguments
) : ViewModel() {

    private val _productState = MutableStateFlow<ResultEvent<Product>>(ResultEvent.Loading)
    val productState = _productState.asStateFlow()

    init {
        // Retrieve the productId from the navigation arguments
        savedStateHandle.get<Int>(AppConstants.KEY_PRODUCT_ID)?.let { productId ->
            if (productId != -1) {
                getProductDetails(productId)
            } else {
                // Handle the case where the ID is invalid
                _productState.value =
                    ResultEvent.Error(stringProvider.getString(R.string.str_error_invalid_product_id))
            }
        }
    }

    private fun getProductDetails(productId: Int) {
        getProductByIdUseCase(productId).onEach { result ->
            _productState.value = result
        }.launchIn(viewModelScope)
    }
}
