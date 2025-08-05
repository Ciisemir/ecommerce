package com.example.ecommerce
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.gestures.draggable
import androidx.compose.foundation.gestures.rememberDraggableState
import androidx.compose.ui.input.pointer.pointerInput


data class PromoItem(
    val color: Color,
    val title: String,
    val subtitle: String,
    val subSubtitle: String,
    val imageRes: Int
)
@Composable
fun PromoBanner(totalDots: Int = 4) {
    val promoItems = listOf(
        PromoItem(
            color = Color(0xFF5767CC),
            title = "Get Winter Discount",
            subtitle = "20% Off",
            subSubtitle = "For Children",
            imageRes = R.drawable.s8
        ),
        PromoItem(
            color = Color(0xFFF19903),
            title = "Get Winter Discount",
            subtitle = "15% Off",
            subSubtitle = "LG TV",
            imageRes = R.drawable.s18
        ),
        PromoItem(
            color = Color.Black,
            title = "Black Friday Offer",
            subtitle = "50% Off",
            subSubtitle = "Limited Time",
            imageRes = R.drawable.s17
        ),
        PromoItem(
            color = Color(0xFF5F6062),
            title = "Get Winter Discount",
            subtitle = "15% Off",
            subSubtitle = "Nike shoes",
            imageRes = R.drawable.s16
        )
    )

    var currentIndex by remember { mutableStateOf(0) }

    // Auto-change 4 seconds
    LaunchedEffect(currentIndex) {
        delay(4000)
        currentIndex = (currentIndex + 1) % promoItems.size
    }

    val gestureModifier = Modifier.pointerInput(currentIndex) {
        detectHorizontalDragGestures { _, dragAmount ->
            if (dragAmount > 50) {
                currentIndex = if (currentIndex > 0) currentIndex - 1 else promoItems.lastIndex
            } else if (dragAmount < -50) {
                currentIndex = (currentIndex + 1) % promoItems.size
            }
        }
    }

    val currentItem = promoItems[currentIndex]

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(vertical = 16.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(161.dp)
                .then(gestureModifier) // apply the swipe gesture here
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(145.dp),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(
                    containerColor = currentItem.color
                ),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        verticalArrangement = Arrangement.Center,
                        modifier = Modifier
                            .weight(1f)
                            .padding(end = 8.dp)
                    ) {
                        Text(
                            text = currentItem.title,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = Color.White,
                                fontSize = 14.sp
                            )
                        )
                        Text(
                            text = currentItem.subtitle,
                            style = MaterialTheme.typography.headlineMedium.copy(
                                color = Color.White,
                                fontWeight = FontWeight.Bold,
                                fontSize = 26.sp
                            )
                        )
                        Text(
                            text = currentItem.subSubtitle,
                            style = MaterialTheme.typography.bodyMedium.copy(
                                color = Color.White,
                                fontSize = 14.sp
                            )
                        )
                    }
                }
            }

            Image(
                painter = painterResource(id = currentItem.imageRes),
                contentDescription = "Promo Image",
                modifier = Modifier
                    .then(
                        if (currentItem.imageRes == R.drawable.s16)
                            Modifier.size(170.dp)
                        else
                            Modifier.height(157.dp).aspectRatio(1f)
                    )
                    .align(Alignment.CenterEnd)
                    .offset(y = -3.5.dp)
            )
        }

        Spacer(modifier = Modifier.height(4.dp))

        Row(
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            repeat(promoItems.size) { index ->
                val isSelected = index == currentIndex
                Box(
                    modifier = Modifier
                        .padding(horizontal = 4.dp)
                        .size(10.dp)
                        .clip(CircleShape)
                        .background(if (isSelected) Color(0xFF5767CC) else Color.Gray)
                        .clickable { currentIndex = index }
                )
            }
        }
    }
}
