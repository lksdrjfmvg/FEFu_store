@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.fefustore

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import androidx.compose.ui.res.painterResource

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CatalogScreen(onProductClick: (Int) -> Unit) {
    val products = getMockProducts()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("10:42") }, navigationIcon = { IconButton(onClick = {}) {Text("←") } }, actions = { IconButton(onClick = {}) { Icon(Icons.Default.ShoppingCart, contentDescription = "Корзина")
                    }
                }
            )
        }
    ) { paddingValues -> Column(modifier = Modifier.fillMaxSize().padding(paddingValues)
        ) {
            Text(text = "Главная / Меню / Товары без мод...", modifier = Modifier.padding(16.dp), fontSize = 14.sp, color = Color.Gray)
            Row(modifier = Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                listOf("Новинки", "Джинсы", "Футболки").forEach { category -> FilterChip(selected = false, onClick = {}, label = { Text(category) }) }
            }
            LazyColumn(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(16.dp)
            ) { items(products) { product -> ProductCard(product = product, onClick = { onProductClick(product.id) }) } }
        }
    }
}

@Composable
fun ProductCard(product: Product, onClick: () -> Unit) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth(), elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(modifier = Modifier.padding(12.dp)
        ) {
            Image(painter = painterResource(id = getImageResourceForProduct(product.id)), contentDescription = product.name, modifier = Modifier.size(100.dp).clip(RoundedCornerShape(8.dp)),contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(modifier = Modifier.weight(1f)
            ) {
                Text(text = product.name, fontWeight = FontWeight.Bold, fontSize = 16.sp
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(text = product.description, fontSize = 14.sp, color = Color.Gray, maxLines = 2
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(text = "${product.price} ₽", fontWeight = FontWeight.Bold, fontSize = 18.sp, color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

fun getMockProducts(): List<Product> {
    return listOf(
        Product(
            id = 1,
            name = "Блейзер прямого кроя",
            description = "Двубортный блейзер на основе лиоцелла и вискозы.",
            price = 2970,
            imageUrl = "https://fakestoreapi.com/img/81fPKd-2AYL._AC_SL1500_.jpg",
            category = "Одежда"
        ),
        Product(
            id = 2,
            name = "Кардиган из хлопка",
            description = "Короткие рукава. Застежка на пуговицы.",
            price = 14999,
            imageUrl = "https://fakestoreapi.com/img/71-3HjGNDUL._AC_SY879._SX._UX._SY._UY_.jpg",
            category = "Одежда"
        ),
        Product(
            id = 3,
            name = "Джинсы straight fit",
            description = "Джинсы для повседневного образа",
            price = 8990,
            imageUrl = "https://fakestoreapi.com/img/71YXzeOuslL._AC_UY879_.jpg",
            category = "Джинсы"
        )
    )
}