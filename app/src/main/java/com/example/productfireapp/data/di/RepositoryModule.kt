package com.example.productfireapp.data.di

import com.example.productfireapp.account_screen.repository.AccountRepository
import com.example.productfireapp.account_screen.repository.AccountRepositoryImpl
import com.example.productfireapp.presentation.screens.basket_screen.repository.BasketItemRepositoryImpl
import com.example.productfireapp.data.repositories.CreditCartRepositoryImpl
import com.example.productfireapp.data.repositories.FavoritesRepositoryImpl
import com.example.productfireapp.data.repositories.ShippingAddressRepositoryImpl
import com.example.productfireapp.presentation.screens.home_screen.repository.VegetableRepositoryImpl
import com.example.productfireapp.presentation.screens.basket_screen.repository.BasketItemRepository
import com.example.productfireapp.domain.repositories.CreditCartRepository
import com.example.productfireapp.domain.repositories.FavoritesRepository
import com.example.productfireapp.domain.repositories.ShippingAddressRepository
import com.example.productfireapp.presentation.screens.home_screen.repository.VegetableRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindVegetableRepository(vegetableRepositoryImpl: VegetableRepositoryImpl): VegetableRepository

    @Binds
    @Singleton
    abstract fun bindFavoriteRepository(favoritesRepositoryImpl: FavoritesRepositoryImpl): FavoritesRepository

    @Binds
    @Singleton
    abstract fun bindBasketItemRepository(basketItemRepositoryImpl: BasketItemRepositoryImpl): BasketItemRepository

    @Binds
    @Singleton
    abstract fun bindShippingAddressRepository(shippingAddressRepositoryImpl: ShippingAddressRepositoryImpl): ShippingAddressRepository

    @Binds
    @Singleton
    abstract fun bindCreditCartRepository(creditCartRepositoryImpl: CreditCartRepositoryImpl): CreditCartRepository

    @Binds
    @Singleton
    abstract fun bindAccountRepository(accountRepositoryImpl: AccountRepositoryImpl): AccountRepository
}
