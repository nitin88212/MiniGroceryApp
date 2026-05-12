package com.example.minigroceryapp.ui.cart

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.minigroceryapp.data.local.AppDatabase
import com.example.minigroceryapp.data.local.CartItem
import com.example.minigroceryapp.data.repository.CartRepository
import kotlinx.coroutines.launch

class CartViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: CartRepository
    val allCartItems: LiveData<List<CartItem>>

    init {
        val cartDao = AppDatabase.getDatabase(application).cartDao()
        repository = CartRepository(cartDao)
        allCartItems = repository.allCartItems
    }

    fun addToCart(cartItem: CartItem) = viewModelScope.launch {
        repository.insert(cartItem)
    }

    fun updateQuantity(cartItem: CartItem, quantity: Int) = viewModelScope.launch {
        if (quantity > 0) {
            repository.update(cartItem.copy(quantity = quantity))
        } else {
            repository.delete(cartItem)
        }
    }

    fun removeItem(cartItem: CartItem) = viewModelScope.launch {
        repository.delete(cartItem)
    }

    fun clearCart() = viewModelScope.launch {
        repository.clearCart()
    }
}
