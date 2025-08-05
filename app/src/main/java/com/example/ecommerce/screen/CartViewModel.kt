package com.example.ecommerce.screen

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.ecommerce.CartItem
import com.example.ecommerce.Product


class CartViewModel : ViewModel() {

    // Liiska item-yada cart-ka
    var cartItems = mutableStateListOf<CartItem>()
        private set

    var discount = 4
    var deliveryCharges = 2

    // Ku dar product cusub ama kordhi quantity-ga haddii horey u jiro
    fun addToCart(product: Product) {
        val index = cartItems.indexOfFirst { it.product.id == product.id }
        if (index != -1) {
            val currentItem = cartItems[index]
            cartItems[index] = currentItem.copy(quantity = currentItem.quantity + 1)
        } else {
            cartItems.add(CartItem(product))
        }
    }

    // Ka saar item ka cart
    fun removeFromCart(cartItem: CartItem) {
        cartItems.remove(cartItem)
    }

    // Update quantity, haddii quantity=0 waa la saarayaa
    fun updateQuantity(cartItem: CartItem, newQuantity: Int) {
        val index = cartItems.indexOfFirst { it.product.id == cartItem.product.id }
        if (index != -1) {
            if (newQuantity <= 0) {
                cartItems.removeAt(index)
            } else {
                cartItems[index] = cartItem.copy(quantity = newQuantity)
            }
        }
    }

    // Hel quantity product gaar ah
    fun getQuantity(product: Product): Int {
        return cartItems.find { it.product.id == product.id }?.quantity ?: 0
    }

    // Xisaabi subtotal-ka
    fun subtotal(): Int {
        return cartItems.sumOf { item ->
            item.product.price * item.quantity
        }
    }

    // Total kaarka qiimaha leh discount iyo deliveryCharges
    fun total(): Int {
        return (subtotal() - discount + deliveryCharges).coerceAtLeast(0)
    }

    // Haddii aad rabto clear cart function
    fun clearCart() {
        cartItems.clear()
    }
}

