package com.example.ecommerce

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Divider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import com.example.ecommerce.PaymentOption
import com.example.ecommerce.screen.CartViewModel


@Composable
fun CheckoutScreen(navController: NavHostController, cartViewModel: CartViewModel) {
    var selectedPayment by remember { mutableStateOf("Credit Card") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Header
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { navController.popBackStack() }) {
                Icon(Icons.Default.ArrowBack, contentDescription = "Back")
            }
            Text("Check Out", style = MaterialTheme.typography.headlineSmall)
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Address
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = null,
                tint = Color(0xFF5767CC)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column {
                Text("325 15th Eighth Avenue, NewYork", fontWeight = FontWeight.Bold)
                Text("Saape eaque fugiat ea voluptatum veniam.", color = Color.Gray, fontSize = 12.sp)
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Time
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.Schedule,
                contentDescription = null,
                tint = Color(0xFF5767CC)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Text("6:00 pm, Wednesday 20", fontSize = 14.sp)
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Order Summary
        Card(
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(containerColor = Color(0xFFF9F9F9)),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Order Summary", fontWeight = FontWeight.Bold)

                Spacer(modifier = Modifier.height(12.dp))

                Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
                    Text("Items")
                    Text("${cartViewModel.cartItems.size}")
                }
                Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
                    Text("Subtotal")
                    Text("$${cartViewModel.subtotal()}")
                }
                Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
                    Text("Discount")
                    Text("$${cartViewModel.discount}")
                }
                Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
                    Text("Delivery Charges")
                    Text("$${cartViewModel.deliveryCharges}")
                }

                Divider(modifier = Modifier.padding(vertical = 8.dp))

                Row(Modifier.fillMaxWidth(), Arrangement.SpaceBetween) {
                    Text("Total", fontWeight = FontWeight.Bold)
                    Text("$${cartViewModel.total()}", fontWeight = FontWeight.Bold)
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Payment Method Section
        Text("Choose payment method", fontWeight = FontWeight.Bold)

        Spacer(modifier = Modifier.height(12.dp))

        PaymentOption("Paypal", selectedPayment) { selectedPayment = it }
        PaymentOption("Credit Card", selectedPayment) { selectedPayment = it }
        PaymentOption("Cash", selectedPayment) { selectedPayment = it }

        Spacer(modifier = Modifier.height(12.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = null,
                tint = Color(0xFF5767CC)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text("Add new payment method", color = Color(0xFF5767CC))
        }

        Spacer(modifier = Modifier.weight(1f))

        // Confirm Order Button
        Button(
            onClick = {
                // success snackbar / clear cart
                navController.navigate("home") {
                    popUpTo("home") { inclusive = true }
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp),
            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF5767CC)),
            shape = RoundedCornerShape(30.dp),
            contentPadding = PaddingValues(vertical = 14.dp)
        ) {
            Text("Check Out", color = Color.White, fontSize = 16.sp)
        }
    }
}