package com.example.productfireapp.data.di

import android.app.Application
import androidx.room.Room
import com.example.productfireapp.CheckoutState
import com.example.productfireapp.data.database_migrations.MIGRATION5_6
import com.example.productfireapp.data.database_migrations.MIGRATION6_7
import com.example.productfireapp.data.database_migrations.MIGRATION7_8
import com.example.productfireapp.data.database_migrations.Migration1_2
import com.example.productfireapp.data.database_migrations.Migration2_3
import com.example.productfireapp.data.database_migrations.Migration3_4
import com.example.productfireapp.data.database_migrations.Migration4_5
import com.example.productfireapp.data.db.MainDb
import com.example.productfireapp.domain.dao.AccountDao
import com.example.productfireapp.domain.dao.BasketItemDao
import com.example.productfireapp.domain.dao.CreditCartDao
import com.example.productfireapp.domain.dao.FavoritesDao
import com.example.productfireapp.domain.dao.ShippingAddressDao
import com.example.productfireapp.domain.dao.VegetableDao
import com.example.productfireapp.domain.models.BasketItem
import com.example.productfireapp.domain.models.Vegetable
import com.example.productfireapp.presentation.screens.basket_screen.repository.BasketItemRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.flow.Flow
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MainModule {
    @Provides
    @Singleton
    fun provideMainDb(app: Application): MainDb {
        return Room.databaseBuilder(
            context = app,
            klass = MainDb::class.java,
            name = "main_db"
        )
            .addMigrations(
                Migration1_2, Migration2_3,
                Migration3_4, Migration4_5,
                MIGRATION5_6, MIGRATION6_7,
                MIGRATION7_8
            ).build()
    }
    @Provides
    fun provideVegetableDao(mainDb: MainDb): VegetableDao {
        return mainDb.vegetableDao()
    }

    @Provides
    fun provideFavoriteDao(mainDb: MainDb): FavoritesDao {
        return mainDb.favoritesDao()
    }

    @Provides
    fun provideBasketItemDao(mainDb: MainDb): BasketItemDao {
        return mainDb.basketItemDao()
    }

    @Provides
    fun provideShippingAddressDao(mainDb: MainDb): ShippingAddressDao {
        return mainDb.shippingAddressDao()
    }

    @Provides
    fun provideCreditCartDao(mainDb: MainDb): CreditCartDao {
        return mainDb.creditCartDao()
    }

    @Provides
    fun provideAccountDao(mainDb: MainDb): AccountDao {
        return mainDb.accountDao()
    }
}

