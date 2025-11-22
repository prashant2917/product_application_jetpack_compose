package com.swarajaya.productapplication.products.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.swarajaya.productapplication.core.presentation.ResultEvent
import com.swarajaya.productapplication.products.domain.GetProductListUseCase
import com.swarajaya.productapplication.products.domain.ProductList
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductViewModel @Inject constructor(private val getProductListUseCase: GetProductListUseCase) : ViewModel() {
    private val _productListState = MutableStateFlow<ResultEvent<ProductList>>(ResultEvent.Loading)
    val productListState: StateFlow<ResultEvent<ProductList>> = _productListState

    fun getProductList() {
      viewModelScope.launch {
          getProductListUseCase().collect {
              _productListState.value = it
          }
      }
     }
}