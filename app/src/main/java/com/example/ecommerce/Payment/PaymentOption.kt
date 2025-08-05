package com.example.ecommerce

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp



@Composable
fun PaymentOption(title: String, selected: String, onSelect: (String) -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onSelect(title) }
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Icon hint (customize icons here if you want!)
        val icon = when (title) {
            "Paypal" -> painterResource(id = R.drawable.s12) // add your icon
            "Credit Card" -> painterResource(id = R.drawable.s13)
            "Cash" -> painterResource(id = R.drawable.s15)
            else -> null
        }

        icon?.let {
            Image(painter = it, contentDescription = title, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(10.dp))
        }

        Text(title, modifier = Modifier.weight(1f))

        RadioButton(
            selected = selected == title,
            onClick = { onSelect(title) },
            colors = RadioButtonDefaults.colors(selectedColor = Color(0xFF5767CC))
        )
    }
}

