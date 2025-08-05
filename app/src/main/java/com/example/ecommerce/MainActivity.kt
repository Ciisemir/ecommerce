package com.example.ecommerce

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.ecommerce.profile.S1Screen
import com.example.ecommerce.profile.S2Screen
import com.example.ecommerce.screen.CartScreen
import com.example.ecommerce.screen.CartViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MainScreen()
        }
    }
}

val allProducts = listOf(
    Product(id = 1, name = "Watch", brand = "Watch", price = 40, imageRes = R.drawable.s1),
    Product(id = 2, name = "Nike Shoes", brand = "Nike Shoes", price = 430, imageRes = R.drawable.s2),
    Product(id = 3, name = "Airpods", brand = "Airpods", price = 333, imageRes = R.drawable.s3),
    Product(id = 4, name = "LG TV", brand = "LG TV", price = 330, imageRes = R.drawable.s4),
    Product(id = 5, name = "Hoodie", brand = "Hoodie", price = 50, imageRes = R.drawable.s5),
    Product(id = 6, name = "Jacket", brand = "Jacket", price = 400, imageRes = R.drawable.s6),
    Product(id = 7, name = "Teen1", brand = "Teen1", price = 230, imageRes = R.drawable.s9),
    Product(id = 8, name = "Teen2", brand = "Teen2", price = 900, imageRes = R.drawable.s10)
)

@Composable
fun MainScreen() {
    val navController = rememberNavController()
    val cartViewModel = remember { CartViewModel() }

    val currentBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = currentBackStackEntry?.destination?.route

    val noBottomBarRoutes = listOf(
        "productDetail/{productId}",
        "checkout",
        "cart",
        "settings"
    )

    Scaffold(
        bottomBar = {
            if (currentRoute !in noBottomBarRoutes &&
                !(currentRoute?.startsWith("productDetail") == true) // to match dynamic routes
            ) {
                BottomNavBar(navController)
            }
        }
    ) { padding ->
        NavHost(
            navController = navController,
            startDestination = "home",
            modifier = Modifier.padding(padding)
        ) {
            composable("home") {
                HomeScreen(navController, cartViewModel)
            }
            composable("products") {
                ProductListScreen(navController, cartViewModel)
            }
            composable("profile") {
                S1Screen(navController)
            }
            composable("settings") {
                S2Screen(navController)
            }
            composable("cart") {
                CartScreen(navController, cartViewModel)
            }
            composable("checkout") {
                CheckoutScreen(navController, cartViewModel)
            }
            composable("productDetail/{productId}") { backStackEntry ->
                val productId = backStackEntry.arguments?.getString("productId")?.toIntOrNull()
                val product = allProducts.find { it.id == productId }

                product?.let {
                    ProductDetailScreen(
                        product = it,
                        onAddToCart = { cartViewModel.addToCart(it) },
                        navController = navController
                    )
                }
            }
        }
    }
}

data class Product(
    val id: Int,
    val name: String,
    val brand: String,
    val price: Int,  // Halkan hadda waa Int halkii uu ahaan lahaa String
    val imageRes: Int
)


data class CartItem(
    val product: Product,
    val quantity: Int = 1
)



@Composable
fun HomeScreen(navController: NavHostController, cartViewModel: CartViewModel) {
    val featuredProducts = listOf(
        Product(id = 1, name = "Watch", brand = "Watch", price = 40, imageRes = R.drawable.s1),
        Product(id = 2, name = "Nike Shoes", brand = "Nike Shoes", price = 430, imageRes = R.drawable.s2),
        Product(id = 3, name = "Airpods", brand = "Airpods", price = 333, imageRes = R.drawable.s3),
    )

    val popularProducts = listOf(
        Product(id = 4, name = "LG TV", brand = "LG TV", price = 330, imageRes = R.drawable.s4),
        Product(id = 5, name = "Hoodie", brand = "Hoodie", price = 50, imageRes = R.drawable.s5),
        Product(id = 6, name = "Jacket", brand = "Jacket", price = 400, imageRes = R.drawable.s6),
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        HeaderSection()

        Spacer(Modifier.height(16.dp))

        SearchBar(navController)

        Spacer(Modifier.height(8.dp))

        PromoBanner()

        Spacer(Modifier.height(1.dp))

        ProductSection(
            title = "Featured",
            products = featuredProducts,
            onSeeAllClick = { navController.navigate("products") },
            onAddToCart = { cartViewModel.addToCart(it) },
            onIncrease = { cartViewModel.addToCart(it) },
            onDecrease = { product ->
                val currentQty = cartViewModel.getQuantity(product)
                if (currentQty > 0) {
                    cartViewModel.updateQuantity(CartItem(product, currentQty), currentQty - 1)
                }
            },
            navController = navController,
            getQuantity = { product -> cartViewModel.getQuantity(product) }
        )

        Spacer(Modifier.height(16.dp))

        ProductSection(
            title = "Most Popular",
            products = popularProducts,
            onSeeAllClick = { navController.navigate("products") },
            onAddToCart = { cartViewModel.addToCart(it) },
            onIncrease = { cartViewModel.addToCart(it) },
            onDecrease = { product ->
                val currentQty = cartViewModel.getQuantity(product)
                if (currentQty > 0) {
                    cartViewModel.updateQuantity(CartItem(product, currentQty), currentQty - 1)
                }
            },
            navController = navController,
            getQuantity = { product -> cartViewModel.getQuantity(product) }
        )

        Spacer(Modifier.height(32.dp))
    }
}









