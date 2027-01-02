package com.example.productfireapp.navigation

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.productfireapp.account_screen.greetingscreen.ui.GreetingScreen
import com.example.productfireapp.add_credit_card.AddCreditCardScreen
import com.example.productfireapp.presentation.screens.shipping_adress.question_screen.ui.QuestionScreen
import com.example.productfireapp.presentation.screens.basket_screen.BasketScreen
import com.example.productfireapp.bottom_nav_bar.data.BottomMenuItem
import com.example.productfireapp.bottom_nav_bar.ui.BottomMenu
import com.example.productfireapp.presentation.screens.order_succes.OrderSuccessScreen
import com.example.productfireapp.payment_method.PaymentScreen
import com.example.productfireapp.presentation.screens.filter.ui.FilterResultScreen
import com.example.productfireapp.presentation.screens.filter.ui.FilterScreen
import com.example.productfireapp.presentation.screens.filter.ui.SearchResultScreen
import com.example.productfireapp.presentation.screens.favorites.FavoritesList
import com.example.productfireapp.presentation.screens.home_screen.HomeScreen
import com.example.productfireapp.presentation.screens.home_screen.ProductsList
import com.example.productfireapp.presentation.screens.shipping_method.ShippingMethodScreen
import com.example.productfireapp.presentation.screens.shipping_adress.screen.NewAddressScreen
import com.example.productfireapp.track_order.TrackOrderScreen
import com.example.productfireapp.account_screen.ui.AccountScreen
import com.example.productfireapp.domain.models.Account
import com.example.productfireapp.navigation.viewModel.NavUiEvents
import com.example.productfireapp.navigation.viewModel.NavigationGraphViewModel

@Composable
fun NavigationGraph(
    viewModel: NavigationGraphViewModel = hiltViewModel()
) {
    val navController = rememberNavController()
    val viewModelStoreOwner = requireNotNull(
        LocalViewModelStoreOwner.current
    ) { }
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val destination = navBackStackEntry?.destination

    LaunchedEffect(Unit) {
        viewModel.uiEvents.collect { events ->
            when (events) {
                NavUiEvents.OnAccountScreenNavigate -> {
                    navController.navigate(NavigationRoutes.AccountScreen)
                }

                NavUiEvents.OnGreetingScreenNavigate -> {
                    navController.navigate(NavigationRoutes.GreetingScreen)
                }
            }
        }
    }

    val showBottomMenu =
        destination?.hasRoute<NavigationRoutes.Basket>() != true &&
                destination?.hasRoute<NavigationRoutes.Favorites>() != true &&
                destination?.hasRoute<NavigationRoutes.ProductList>() != true &&
                destination?.hasRoute<NavigationRoutes.Filter>() != true &&
                destination?.hasRoute<NavigationRoutes.SearchResult>() != true &&
                destination?.hasRoute<NavigationRoutes.ShippingMethodScreen>() != true &&
                destination?.hasRoute<NavigationRoutes.ShippingAddressScreen>() != true &&
                destination?.hasRoute<NavigationRoutes.PaymentMethodScreen>() != true &&
                destination?.hasRoute<NavigationRoutes.Question>() != true &&
                destination?.hasRoute<NavigationRoutes.TrackOrder>() != true &&
                destination?.hasRoute<NavigationRoutes.OrderSuccess>() != true

    var selectedItemTitle by rememberSaveable {
        mutableStateOf(BottomMenuItem.Home.title)
    }
    Scaffold(
        bottomBar = {
            if (showBottomMenu) {
                BottomMenu(
                    selectedItemTitle = selectedItemTitle,

                    onItemClick = { title ->
                        selectedItemTitle = title
                        if (title == BottomMenuItem.User.title) {
                            viewModel.checkExistAccount()
                        } else {
                            val destination = when (title) {
                                BottomMenuItem.Home.title -> NavigationRoutes.Home
                                BottomMenuItem.Favorites.title -> NavigationRoutes.Favorites
                                BottomMenuItem.Basket.title -> NavigationRoutes.Basket
                                else -> return@BottomMenu
                            }
                            navController.navigate(destination) {
                                popUpTo(NavigationRoutes.Home) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                        }
                    }
                )
            }
        }
    ) { paddingValues ->
        NavHost(
            navController = navController,
            startDestination = NavigationRoutes.Home,
            modifier = Modifier
                .padding(paddingValues),
            //route = TODO(),
            //   typeMap = TODO(),
            //   enterTransition = TODO(),
            //   exitTransition = TODO(),
            //    popEnterTransition = TODO(),
            //    popExitTransition = TODO(),
            //     sizeTransform = TODO()
        ) {
            composable<NavigationRoutes.Home>(
                enterTransition = {
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Right,
                        animationSpec = tween(
                            durationMillis = 500,
                            easing = FastOutSlowInEasing
                        )
                    )
                }
            ) {
                HomeScreen(
                    toProductListNavigate = {
                        navController.navigate(NavigationRoutes.ProductList)
                    },
                    toFilterScreenClick = {
                        navController.navigate(NavigationRoutes.Filter)
                    },
                    onSearchResultClick = {
                        navController.navigate(NavigationRoutes.SearchResult)
                    }
                )
            }

            composable<NavigationRoutes.SearchResult>(
                enterTransition = {
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Right,
                        animationSpec = tween(
                            durationMillis = 500,
                            easing = FastOutSlowInEasing
                        )
                    )
                }
            ) {
                SearchResultScreen(
                    onFilterScreen = {
                        navController.navigate(NavigationRoutes.Filter)
                    },
                    viewModelStoreOwner = viewModelStoreOwner
                )
            }
            composable<NavigationRoutes.OrderSuccess>(
                enterTransition = {
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Left,
                        animationSpec = tween(
                            durationMillis = 500,
                            easing = FastOutSlowInEasing
                        )
                    )
                }
            ) {
                OrderSuccessScreen(
                    backClick = {
                        navController.navigate(NavigationRoutes.Home)
                    },
                    onTrackClick = {
                        navController.navigate(NavigationRoutes.TrackOrder)
                    }
                )
            }
            composable<NavigationRoutes.GreetingScreen>(
                enterTransition = {
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Left,
                        animationSpec = tween(
                            durationMillis = 500,
                            easing = FastOutSlowInEasing
                        )
                    )
                }
            ) {
                GreetingScreen(
                    backClick = { navController.navigate(NavigationRoutes.Home) }
                )
            }
            composable<NavigationRoutes.ShippingMethodScreen>(
                enterTransition = {
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Left,
                        animationSpec = tween(
                            durationMillis = 500,
                            easing = FastOutSlowInEasing
                        )
                    )
                }
            ) {
                ShippingMethodScreen(
                    onHomeScreen = {
                        navController.navigate(NavigationRoutes.Home)
                    },
                    onNewAddressScreen = {
                        navController.navigate(NavigationRoutes.ShippingAddressScreen)
                    },
                    onDefaultAddressScreen = {

                    },
                    backToBasketScreenClick = { navController.popBackStack() }
                )
            }
            composable<NavigationRoutes.FilterResult> {
                FilterResultScreen()
            }
            composable<NavigationRoutes.AccountScreen>(
                enterTransition = {
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Left,
                        animationSpec = tween(
                            durationMillis = 500,
                            easing = FastOutSlowInEasing
                        )
                    )
                }
            ) {
                AccountScreen(
                    onAddressesListNavigate = {},
                    onCardsListNavigate = {},
                    onDescriptionScreenNavigate = {},
                    onFavoritesScreenNavigate = {
                        navController.navigate(NavigationRoutes.Favorites)
                    },
                    onNotificationsListNavigate = {

                    },
                    onOrdersListNavigate = {},
                    onTransactionsListNavigate = {}
                )
            }

            composable<NavigationRoutes.Basket>(
                enterTransition = {
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Left,
                        animationSpec = tween(
                            durationMillis = 500,
                            easing = FastOutSlowInEasing
                        )
                    )
                }
            ) {
                BasketScreen(
                    backClick = {
                        navController.popBackStack()
                    },
                    onShippingMethodNavigate = {
                        navController.navigate(NavigationRoutes.ShippingMethodScreen)
                    }
                )
            }

            composable<NavigationRoutes.Favorites>(
                enterTransition = {
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Left,
                        animationSpec = tween(
                            durationMillis = 500,
                            easing = FastOutSlowInEasing
                        )
                    )
                }
            ) {
                FavoritesList(
                    backToHome = {
                        navController.popBackStack()
                    }
                )
            }

            composable<NavigationRoutes.ProductList>(
                enterTransition = {
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Left,
                        animationSpec = tween(
                            durationMillis = 500,
                            easing = FastOutSlowInEasing
                        )
                    )
                }
            ) {
                ProductsList(
                    backToHomeScreenClick = {
                        navController.popBackStack()
                    }
                )
            }

            composable<NavigationRoutes.AddCard>(
                enterTransition = {
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Left,
                        animationSpec = tween(
                            durationMillis = 500,
                            easing = FastOutSlowInEasing
                        )
                    )
                }
            )
            {
                AddCreditCardScreen(
                    backClick = {
                        navController.popBackStack()
                    }
                )
            }

            composable<NavigationRoutes.PaymentMethodScreen>(
                enterTransition = {
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Left,
                        animationSpec = tween(
                            durationMillis = 500,
                            easing = FastOutSlowInEasing
                        )
                    )
                }
            ) {
                PaymentScreen(
                    backClick = {
                        navController.popBackStack()
                    }
                )
            }

            composable<NavigationRoutes.Question>(
                enterTransition = {
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Left,
                        animationSpec = tween(
                            durationMillis = 500,
                            easing = FastOutSlowInEasing
                        )
                    )
                }
            ) {
                QuestionScreen(
                    backClick = {
                        navController.popBackStack()
                    },
                    onAddCardScreen = {
                        navController.navigate(NavigationRoutes.AddCard)
                    },
                    onOrderSuccess = {
                        navController.navigate(NavigationRoutes.OrderSuccess)
                    },
                    onCancelClick = {
                        navController.navigate(NavigationRoutes.Home) {
                            popUpTo<NavigationRoutes.Home> {
                                inclusive = false
                            }
                            launchSingleTop = true
                        }
                    }
                )
            }
            composable<NavigationRoutes.ShippingAddressScreen>(
                enterTransition = {
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Left,
                        animationSpec = tween(
                            durationMillis = 500,
                            easing = FastOutSlowInEasing
                        )
                    )
                }
            ) {
                NewAddressScreen(
                    onDefaultCardScreen = {

                    },
                    onQuestionScreen = {
                        navController.navigate(NavigationRoutes.Question)
                    },
                    backToShippingMethodScreenClick = {
                        navController.popBackStack()
                    }
                )
            }
            composable<NavigationRoutes.TrackOrder>(
                enterTransition = {
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Left,
                        animationSpec = tween(
                            durationMillis = 500,
                            easing = FastOutSlowInEasing
                        )
                    )
                }
            ) {
                TrackOrderScreen(
                    backClick = { navController.popBackStack() }
                )
            }
            composable<NavigationRoutes.Filter>(
                enterTransition = {
                    slideIntoContainer(
                        towards = AnimatedContentTransitionScope.SlideDirection.Left,
                        animationSpec = tween(
                            durationMillis = 500,
                            easing = FastOutSlowInEasing
                        )
                    )
                }
            ) {
                FilterScreen(
                    backToHomeClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}


