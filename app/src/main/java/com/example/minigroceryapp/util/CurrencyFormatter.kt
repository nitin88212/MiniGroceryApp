package com.example.minigroceryapp.util

import java.util.Locale

object CurrencyFormatter {
    fun rupees(amount: Double): String {
        val formattedAmount = if (amount % 1.0 == 0.0) {
            amount.toInt().toString()
        } else {
            String.format(Locale.US, "%.2f", amount)
        }
        return "\u20B9$formattedAmount"
    }
}
