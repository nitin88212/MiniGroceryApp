package com.example.minigroceryapp.data.repository

import androidx.lifecycle.LiveData
import com.example.minigroceryapp.data.local.CartDao
import com.example.minigroceryapp.data.local.CartItem

class CartRepository(private val cartDao: CartDao) {
    val allCartItems: LiveData<List<CartItem>> = cartDao.getAllCartItems()

    suspend fun insert(cartItem: CartItem) {
        val existingItem = cartDao.getCartItemById(cartItem.id)
        if (existingItem != null) {
            existingItem.quantity += 1
            cartDao.update(existingItem)
        } else {
            cartDao.insert(cartItem)
        }
    }

    suspend fun update(cartItem: CartItem) {
        cartDao.update(cartItem)
    }

    suspend fun delete(cartItem: CartItem) {
        cartDao.delete(cartItem)
    }

    suspend fun clearCart() {
        cartDao.clearCart()
    }
}
