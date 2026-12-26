package com.gopalpoddar.pickdeck.presentation.navigation

import kotlinx.serialization.Serializable

sealed interface Route{

    // Bina Bottom Nav wali screens
    @Serializable
    data object Auth : Route

    @Serializable
    data class ProductDetails(val productId: Int) : Route

    @Serializable
    data object Checkout : Route

    // Bottom Nav wali 4 main screens
    @Serializable
    data object Home : Route

    @Serializable
    data object Cart : Route

    @Serializable
    data object Wishlist : Route

    @Serializable
    data object Profile : Route

}