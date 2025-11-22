package com.swarajaya.productapplication.products.presentation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.twotone.Star
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.dimensionResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.swarajaya.productapplication.R
import com.swarajaya.productapplication.core.presentation.AppNavigationScreen
import com.swarajaya.productapplication.main.ui.theme.rating_icon_color
import com.swarajaya.productapplication.products.domain.model.Product

@Composable
fun ProductItem(product: Product, modifier: Modifier, navController: NavController) {
    Card(
        modifier = modifier,
        onClick = { navController.navigate("${AppNavigationScreen.PRODUCT_DETAILS.name}/${product.id}") }) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(dimensionResource(R.dimen.padding_small))
        ) {
            ProductImage(imageUrl = product.images?.get(0))
            ProductInformation(product = product)
        }
    }
}

@Composable
fun ProductImage(
    imageUrl: String?,
    modifier: Modifier = Modifier
) {
    AsyncImage(
        model = ImageRequest.Builder(context = LocalContext.current)
            .data(imageUrl)
            .crossfade(true)
            .build(),
        error = painterResource(R.drawable.ic_broken_image),
        placeholder = painterResource(R.drawable.loading_img),
        contentDescription = imageUrl,
        contentScale = ContentScale.Crop,
        modifier = modifier
            .size(dimensionResource(R.dimen.product_image_size))
            .padding(top = 8.dp)
    )
}

@Composable
fun ProductInformation(
    product: Product
) {
    Column(modifier = Modifier.padding(8.dp)) {
        Text(
            text = product.title.toString(),
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(top = dimensionResource(R.dimen.padding_small))
        )
        Text(
            text = product.description.toString(),
            style = MaterialTheme.typography.bodySmall,
            modifier = Modifier.padding(top = 10.dp)
        )
        Row(modifier = Modifier.padding(top = 10.dp)) {
            Icon(
                imageVector = Icons.TwoTone.Star,
                contentDescription = product.rating.toString(),
                tint = rating_icon_color
            )

            Text(
                text = product.rating.toString(),
                style = MaterialTheme.typography.titleSmall,
                modifier = Modifier.padding(start = 4.dp, top = 4.dp)
            )
        }

        Text(
            text = LocalContext.current.getString(
                R.string.str_product_price,
                product.price.toString()
            ),
            style = MaterialTheme.typography.titleSmall,
            modifier = Modifier.padding(start = 4.dp, top = 4.dp),
            color = Color.Red
        )

    }
}