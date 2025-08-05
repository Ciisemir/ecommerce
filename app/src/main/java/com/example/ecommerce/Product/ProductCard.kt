package com.example.ecommerce

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
@Composable
fun ProductCard(
    product: Product,
    quantityInCart: Int = 0,
    onAddToCart: (Product) -> Unit,
    onIncrease: (Product) -> Unit = onAddToCart,
    onDecrease: (Product) -> Unit = {},
    navController: NavHostController? = null,
    isFavorite: Boolean = false,
    onFavoriteToggle: ((Product) -> Unit)? = null
) {
    Card(
        modifier = Modifier
            .width(135.8.dp)
            .padding(horizontal = 6.dp)
            .clickable(
                onClick = { navController?.navigate("productDetail/${product.id}") },
                indication = null,
                interactionSource = remember { MutableInteractionSource() }
            )
    ) {
        Column(modifier = Modifier.padding(bottom = 1.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(90.dp)
            ) {
                Image(
                    painter = painterResource(product.imageRes),
                    contentDescription = product.name,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )

                Icon(
                    imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = if (isFavorite) Color.Red else Color.White,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(6.dp)
                        .size(20.dp)
                        .clickable {
                            onFavoriteToggle?.invoke(product)
                        }
                )
            }

            Text(
                text = product.name,
                style = MaterialTheme.typography.bodyMedium.copy(color = Color(0xFF000000)),
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(start = 8.dp, end = 8.dp, top = 4.dp)
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 8.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                // Halkan waa meesha qiimaha la muujiyo, Int -> String conversion oo leh $
                Text(
                    text = "$${product.price * if (quantityInCart > 0) quantityInCart else 1}",
                    style = MaterialTheme.typography.bodySmall.copy(color = Color(0xFF5767CC)),
                    fontWeight = FontWeight.Bold
                )


                if (quantityInCart == 0) {
                    IconButton(
                        onClick = { onAddToCart(product) },
                        modifier = Modifier
                            .background(Color(0xFF5767CC), shape = CircleShape)
                            .size(28.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.Add,
                            contentDescription = "Add to cart",
                            tint = Color.White,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                } else {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = { onDecrease(product) },
                            modifier = Modifier
                                .background(Color(0xFF5767CC), shape = CircleShape)
                                .size(28.dp)
                        ) {
                            Icon(Icons.Default.Remove, contentDescription = "Remove", tint = Color.White)
                        }

                        Text(
                            quantityInCart.toString(),
                            modifier = Modifier.padding(horizontal = 4.dp),
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF5767CC)
                        )

                        IconButton(
                            onClick = { onIncrease(product) },
                            modifier = Modifier
                                .background(Color(0xFF5767CC), shape = CircleShape)
                                .size(28.dp)
                        ) {
                            Icon(Icons.Default.Add, contentDescription = "Add", tint = Color.White)
                        }
                    }
                }
            }
        }
    }
}


