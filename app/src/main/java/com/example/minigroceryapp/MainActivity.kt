package com.example.minigroceryapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.ViewModelProvider
import com.example.minigroceryapp.ui.GroceryApp
import com.example.minigroceryapp.ui.cart.CartViewModel
import com.example.minigroceryapp.ui.home.HomeViewModel
import com.example.minigroceryapp.ui.theme.MiniGroceryAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val homeViewModel = ViewModelProvider(this)[HomeViewModel::class.java]
        val cartViewModel = ViewModelProvider(this)[CartViewModel::class.java]

        setContent {
            MiniGroceryAppTheme {
                GroceryApp(
                    homeViewModel = homeViewModel,
                    cartViewModel = cartViewModel
                )
            }
        }
    }
}
