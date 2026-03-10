package com.example.fefustore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.fefustore.ui.theme.FEFUStoreTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            FEFUStoreTheme {
                Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background
                ) {
                    FEFUStoreApp()
                }
            }
        }
    }
}

@Composable
fun FEFUStoreApp() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "catalog"
    ) {
        composable("catalog") {
            CatalogScreen(onProductClick = { productId -> navController.navigate("product/$productId")
                }
            )
        }
        composable("product/{productId}") { backStackEntry -> val productId = backStackEntry.arguments?.getString("productId")?.toInt() ?: 1
            ProductScreen(productId = productId, onBackClick = { navController.popBackStack() }
            )
        }
    }
}