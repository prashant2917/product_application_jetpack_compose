package com.swarajaya.productapplication.products.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.swarajaya.productapplication.R
import com.swarajaya.productapplication.core.presentation.AppHeader
import com.swarajaya.productapplication.core.presentation.AppNavigationScreen
import com.swarajaya.productapplication.core.presentation.ResultEvent
import com.swarajaya.productapplication.core.presentation.getScreenTitle
import com.swarajaya.productapplication.products.domain.model.Product
import com.swarajaya.productapplication.products.presentation.viewmodel.ProductDetailsViewModel
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductDetailsScreen(
    navController: NavHostController,
    viewModel: ProductDetailsViewModel = hiltViewModel()
) {
    val productState by viewModel.productState.collectAsState()
    val productTitle =
        remember { mutableStateOf(AppNavigationScreen.PRODUCT_LIST.name.getScreenTitle(context = navController.context)) }

    Scaffold(
        topBar = {
            AppHeader(
                title = productTitle.value,
                navController = navController,
                showBackButton = true
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp),
            contentAlignment = Alignment.Center
        ) {
            when (val state = productState) {
                is ResultEvent.Idle -> {}
                is ResultEvent.Loading -> {
                    CircularProgressIndicator()
                }

                is ResultEvent.Error -> {
                    Text(
                        text = state.message,
                        color = MaterialTheme.colorScheme.error
                    )
                }

                is ResultEvent.Success -> {
                    productTitle.value =
                        state.data.title ?: AppNavigationScreen.PRODUCT_LIST.name.getScreenTitle(
                            context = navController.context
                        )
                    ProductDetailsContent(product = state.data)
                }
            }
        }
    }
}

@Composable
fun ProductDetailsContent(product: Product) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState()) // Make the card content scrollable
        ) {
            // Product Image
            ImageSlider(images = product.images ?: emptyList())


            // Product Info Section
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                // Title and Category
                Text(
                    text = product.title ?: "",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = product.category ?: "",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary
                )

                // Description
                Text(
                    text = product.description ?: "",
                    style = MaterialTheme.typography.bodyLarge
                )

                // Price
                Text(
                    text = LocalContext.current.getString(
                        R.string.str_product_price,
                        product.price.toString()
                    ),
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.SemiBold,
                    color = Color.Red
                )

                // Rating Bar
                RatingBar(
                    rating = String.format(Locale.getDefault(), "%.2f", product.rating).toDouble(),
                    modifier = Modifier.height(20.dp)
                )
            }
        }
    }
}

@Composable
fun RatingBar(
    rating: Double,
    modifier: Modifier = Modifier,
    starColor: Color = Color.Yellow
) {
    Row(modifier = modifier, verticalAlignment = Alignment.CenterVertically) {
        val fullStars = rating.toInt()
        val hasHalfStar = rating - fullStars >= 0.5

        // Full stars
        repeat(fullStars) {
            Icon(Icons.Filled.Star, contentDescription = null, tint = starColor)
        }

        // Half star (optional, simple version just shows full stars)
        // If you want a half star icon, you would need to import one.

        // Empty stars
        repeat(5 - fullStars) {
            Icon(Icons.Filled.Star, contentDescription = null, tint = Color.Gray)
        }

        Text(
            text = " $rating",
            modifier = Modifier.padding(start = 4.dp),
            fontSize = 16.sp,
            color = Color.Gray
        )
    }
}

@Composable
fun ImageSlider(images: List<String>) {
    // Remember the state of the pager (e.g., current page)
    val pagerState = rememberPagerState(pageCount = { images.size })

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(250.dp)
    ) {
        // The Pager itself
        HorizontalPager(
            state = pagerState,
            modifier = Modifier.fillMaxSize()
        ) { page ->
            // Content for each page (an image)
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(images[page]) // Use the image for the current page
                    .crossfade(true)
                    .build(),
                contentDescription = stringResource(
                    R.string.product_image_content_description,
                    page + 1
                ),
                contentScale = ContentScale.Fit,
                modifier = Modifier.fillMaxSize()
            )
        }
        // Page Indicators
        Row(
            Modifier
                .height(50.dp)
                .fillMaxWidth()
                .align(Alignment.BottomCenter), // Position at the bottom-center of the Box
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(images.size) { iteration ->
                val color =
                    if (pagerState.currentPage == iteration) MaterialTheme.colorScheme.primary else Color.LightGray
                Box(
                    modifier = Modifier
                        .padding(4.dp)
                        .clip(CircleShape)
                        .background(color)
                        .size(10.dp)
                )
            }
        }
    }
}
