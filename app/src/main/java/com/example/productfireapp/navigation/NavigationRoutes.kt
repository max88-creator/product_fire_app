package com.example.productfireapp.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed interface NavigationRoutes {
    @Serializable
    data object Home : NavigationRoutes

    @Serializable
    data object OrderSuccess : NavigationRoutes

    @Serializable
    data object TrackOrder : NavigationRoutes

    @Serializable
    data object AddCard : NavigationRoutes {
    }

    @Serializable
    data object SearchResult : NavigationRoutes

    @Serializable
    data object FilterResult : NavigationRoutes

    @Serializable
    data object Filter : NavigationRoutes

    @Serializable
    data object PaymentMethodScreen : NavigationRoutes

    @Serializable
    data object ShippingAddressScreen : NavigationRoutes

    @Serializable
    data object ShippingMethodScreen : NavigationRoutes

    @Serializable
    data object AccountScreen : NavigationRoutes

    @Serializable
    data object GreetingScreen : NavigationRoutes

    @Serializable
    data object Favorites : NavigationRoutes

    @Serializable
    data object Question : NavigationRoutes

    @Serializable
    data object ProductList : NavigationRoutes

    @Serializable
    data object Basket : NavigationRoutes
}

