package com.gopalpoddar.pickdeck.presentation.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.gopalpoddar.pickdeck.di.AppContainer
import com.gopalpoddar.pickdeck.presentation.auth.AuthScreen
import com.gopalpoddar.pickdeck.presentation.auth.AuthViewModel
import com.gopalpoddar.pickdeck.presentation.cart.CartScreen
import com.gopalpoddar.pickdeck.presentation.home.HomeScreen
import com.gopalpoddar.pickdeck.presentation.profile.ProfileScreen
import com.gopalpoddar.pickdeck.presentation.profile.ProfileViewModel
import com.gopalpoddar.pickdeck.presentation.wishlist.WishlistScreen


@Composable
fun PickDeckApp(
    appContainer: AppContainer,
    isUserLoggedIn: Boolean
){
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    val showBottomBar = currentDestination?.let { destination ->
        bottomNavItem.any { destination.hasRoute(it.route::class) }
    } == true

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            if (showBottomBar){
                PickDeckBottomBar(
                    currentDestination = currentDestination,
                    onItemClick = { route->
                        navController.navigate(route){
                            popUpTo(navController.graph.findStartDestination().id){
                                saveState = true
                            }
                            launchSingleTop = true
                            restoreState = true
                        }

                    }
                )
            }
        }
    ) { innerPadding->
        NavHost(
            navController = navController,
            startDestination = if (isUserLoggedIn) Route.Home else Route.Auth,
            modifier = Modifier.padding(innerPadding)
        ){
            composable<Route.Auth>{

                val viewModel: AuthViewModel = viewModel(
                    factory = viewModelFactory {
                        initializer {
                            AuthViewModel(
                                appContainer.authRepeatable
                            )
                        }
                    }
                )
                AuthScreen(
                    viewModel,
                    onLoginSuccess = {
                        navController.navigate(Route.Home){
                            popUpTo(Route.Auth){inclusive=true}
                        }
                    }
                )
            }

            composable<Route.Home> {
                HomeScreen()
            }

            composable<Route.Cart> {
                CartScreen()
            }

            composable<Route.Wishlist> {
                WishlistScreen()
            }

            composable<Route.Profile> {
                val viewModel: ProfileViewModel = viewModel(
                    factory = viewModelFactory {
                        initializer {
                            ProfileViewModel(
                                appContainer.profileRepository
                            )
                        }
                    }
                )
                ProfileScreen(
                    viewModel= viewModel,
                    onBagClick = {
                        navController.navigate(Route.Cart) {
                            launchSingleTop = true
                        }
                    },
                    onLogoutClick = {
                        navController.navigate(Route.Auth) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }
        }

    }
}