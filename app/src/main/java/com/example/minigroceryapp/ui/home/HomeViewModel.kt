package com.example.minigroceryapp.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.minigroceryapp.model.Product

class HomeViewModel : ViewModel() {

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> = _products

    private val _categories = MutableLiveData<List<String>>()
    val categories: LiveData<List<String>> = _categories

    private val _selectedCategory = MutableLiveData("All")
    val selectedCategory: LiveData<String> = _selectedCategory

    private val _searchQuery = MutableLiveData("")
    val searchQuery: LiveData<String> = _searchQuery

    private val allProducts = listOf(
        Product(1, "Fresh Bananas", "Rich in potassium", 50.0, "https://images.unsplash.com/photo-1571771894821-ad990241094d?w=500&q=80", "Fruits"),
        Product(2, "Red Apples", "Sweet and crunchy", 120.0, "https://images.unsplash.com/photo-1567306226416-28f0efdc88ce?w=500&q=80", "Fruits"),
        Product(3, "Fresh Milk", "1 Litre", 60.0, "https://images.unsplash.com/photo-1550583724-b2692b85b150?w=500&q=80", "Dairy"),
        Product(4, "Paneer", "Fresh Cottage Cheese", 180.0, "https://images.unsplash.com/photo-1559564484-e484c204098a?w=500&q=80", "Dairy"),
        Product(5, "Brown Bread", "Whole wheat", 40.0, "https://images.unsplash.com/photo-1509440159596-0249088772ff?w=500&q=80", "Bakery"),
        Product(6, "Eggs", "Pack of 6", 45.0, "https://images.unsplash.com/photo-1506084868730-342b1fbb0046?w=500&q=80", "Dairy"),
        Product(7, "Tomato", "Fresh local", 30.0, "https://images.unsplash.com/photo-1596040033229-a9821ebd058d?w=500&q=80", "Vegetables"),
        Product(8, "Potato", "Pahadi aloo", 25.0, "https://images.unsplash.com/photo-1518977676601-b53f82aba655?w=500&q=80", "Vegetables"),
        Product(9, "Carrot", "Fresh Orange", 40.0, "https://images.unsplash.com/photo-1598170845058-32b9d6a5da37?w=500&q=80", "Vegetables"),
        Product(10, "Strawberries", "Fresh and juicy", 150.0, "https://images.unsplash.com/photo-1464965911861-746a04b4bca6?w=500&q=80", "Fruits")
    )

    init {
        _products.value = allProducts
        _categories.value = listOf("All", "Fruits", "Vegetables", "Dairy", "Bakery")
    }

    fun filterByCategory(category: String) {
        _selectedCategory.value = category
        applyFilters()
    }

    fun searchProducts(query: String) {
        _searchQuery.value = query.trim()
        applyFilters()
    }

    private fun applyFilters() {
        val selectedCategory = _selectedCategory.value ?: "All"
        val searchQuery = _searchQuery.value.orEmpty()

        _products.value = allProducts.filter { product ->
            val matchesCategory = selectedCategory == "All" || product.category == selectedCategory
            val matchesSearch = searchQuery.isBlank() ||
                product.name.contains(searchQuery, ignoreCase = true) ||
                product.category.contains(searchQuery, ignoreCase = true)

            matchesCategory && matchesSearch
        }
    }
}
