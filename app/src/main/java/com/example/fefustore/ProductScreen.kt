package com.example.fefustore

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.foundation.Image

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductScreen(
    productId: Int,
    onBackClick: () -> Unit
) {
    val product = getMockProducts().find { it.id == productId } ?: getMockProducts()[0]
    var selectedSize by remember { mutableStateOf(product.sizes[2]) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("10:42") },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Назад")
                    }
                }
            )
        }
    ) { paddingValues -> Column(modifier = Modifier.fillMaxSize().padding(paddingValues).verticalScroll(rememberScrollState())
        ) {
            Image(painter = painterResource(id = getImageResourceForProduct(product.id)), contentDescription = product.name, modifier = Modifier.fillMaxWidth().height(400.dp).clip(RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp)), contentScale = ContentScale.Crop
            )

            if (product.isNew) {
                Box(modifier = Modifier.padding(16.dp).clip(RoundedCornerShape(4.dp)).background(Color.Red).padding(horizontal = 8.dp, vertical = 4.dp)
                ) {
                    Text(text = "NEW", color = Color.White, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                }
            }

            Column(modifier = Modifier.padding(16.dp)
            ) {
                Text(text = product.name, fontSize = 24.sp, fontWeight = FontWeight.Bold)

                Spacer(modifier = Modifier.height(8.dp))

                Text(text = product.description, fontSize = 14.sp, color = Color.Gray, lineHeight = 20.sp)

                Spacer(modifier = Modifier.height(16.dp))

                Text(text = "Выберите размер", fontSize = 16.sp, fontWeight = FontWeight.Medium)

                Spacer(modifier = Modifier.height(8.dp))

                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(product.sizes.size) { index -> val size = product.sizes[index]
                        FilterChip(selected = selectedSize == size, onClick = { selectedSize = size }, label = { Text(size) }, colors = FilterChipDefaults.filterChipColors(selectedContainerColor = MaterialTheme.colorScheme.primary, selectedLabelColor = Color.White))
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                Button(onClick = { }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(8.dp), colors = ButtonDefaults.buttonColors(containerColor = Color.Black)
                ) {
                    Text(text = "В корзину - ${product.price} ₽", modifier = Modifier.padding(vertical = 8.dp), fontSize = 16.sp, fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}


fun getImageResourceForProduct(productId: Int): Int {
    return when (productId) {
        1 -> R.drawable.blazer
        2 -> R.drawable.cardigan
        3 -> R.drawable.jeans
        else -> R.drawable.blazer
    }
}