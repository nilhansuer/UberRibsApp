package com.example.uberribsapp.root.main.products

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.uberribsapp.data.entity.ProductEntity

@Composable
fun ProductsView(products: List<ProductEntity>) {
    LazyColumn(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        items(products.size) { index ->
            val product = products[index]
            Row(modifier = Modifier.padding(8.dp)) {
                Image(
                    painter = rememberAsyncImagePainter(model = product.thumbnail),
                    contentDescription = product.title,
                    modifier = Modifier.size(100.dp),
                    contentScale = ContentScale.Crop
                )
                Spacer(modifier = Modifier.width(8.dp))
                Column {
                    Text(text = product.title)
                    Text(text = product.description)
                    Text(text = "Price: $${product.price}")
                }
            }
        }
    }
}

@Preview
@Composable
fun ProductsViewPreview(){
    val productsModel = remember { mutableListOf(ProductEntity(0,"Essence","Mascara",400.0, "https://cdn.dummyjson.com/products/images/beauty/Essence%20Mascara%20Lash%20Princess/thumbnail.png")) }
    ProductsView(productsModel)
}