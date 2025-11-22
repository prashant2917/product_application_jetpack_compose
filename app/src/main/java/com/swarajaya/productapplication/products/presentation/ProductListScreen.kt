package com.swarajaya.productapplication.products.presentation

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.swarajaya.productapplication.R
import com.swarajaya.productapplication.core.presentation.AppHeader
import com.swarajaya.productapplication.core.presentation.AppNavigationScreen
import com.swarajaya.productapplication.core.presentation.ResultEvent
import com.swarajaya.productapplication.core.presentation.getScreenTitle
import com.swarajaya.productapplication.products.domain.model.Product
import com.swarajaya.productapplication.products.presentation.viewmodel.ProductViewModel
import com.swarajaya.productapplication.utils.AppLogger
import kotlinx.coroutines.ExperimentalCoroutinesApi

@OptIn(ExperimentalCoroutinesApi::class)
@Composable
fun ProductListScreen(navController: NavHostController, productViewModel: ProductViewModel) {
    val state = productViewModel.productListState.collectAsState().value
    val snackBarHostState = remember { SnackbarHostState() }
    LaunchedEffect(Unit) {

        productViewModel.getProductList()
    }


    Scaffold(
        snackbarHost = { SnackbarHost(snackBarHostState) },
        topBar = {
            AppHeader(
                title = AppNavigationScreen.PRODUCT_LIST.name.getScreenTitle(context = navController.context),
                navController = navController
            )
        }
    ) { contentPadding ->

        Surface(
            modifier = Modifier
                .fillMaxSize()
                .padding(contentPadding),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(8.dp), // Additional padding for content if needed
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = if (state is ResultEvent.Success) Arrangement.Top else Arrangement.Center // Changed to Top to show card at the top
            ) {

                when (state) {
                    is ResultEvent.Idle -> {}
                    is ResultEvent.Success -> {
                        AppLogger.debug(message = "Success ${state.data.productsList?.size}")
                        LazyColumn(modifier = Modifier.padding(12.dp)) {
                            items(
                                items = state.data.productsList ?: emptyList(),
                                key = { product: Product -> product.id ?: 0 }
                            ) { productRow: Product ->
                                ProductItem(
                                    product = productRow,
                                    navController = navController,
                                    modifier = Modifier.padding(dimensionResource(R.dimen.padding_small))
                                )
                            }
                        }
                    }

                    is ResultEvent.Error -> {
                        AppLogger.error(message = "fail ${state.message}")
                        Text(text = "Error ${state.message}")
                    }

                    is ResultEvent.Loading -> {
                        AppLogger.debug(message = "Loading ")
                        CircularProgressIndicator()
                    }

                }

            }
        }
    }


}