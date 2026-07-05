package com.example.navigation_drawwer.Navigation

import android.util.Log
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.navigation_drawwer.Screen.Emergency
import com.example.navigation_drawwer.Screen.History
import com.example.navigation_drawwer.Screen.Home
import com.example.navigation_drawwer.Screen.Learn
import com.example.navigation_drawwer.Screen.LoginScreen

@Composable
fun navcontroller() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination

    val isLoginScreen = currentDestination?.hasRoute(Routes.login::class) ?: true

    Scaffold(
        bottomBar = {
            if (!isLoginScreen) {
                BottomBar(
                    navController = navController,
                    currentDestination = currentDestination,
                )
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.login,
        ) {
            composable<Routes.login> {
                LoginScreen(
                    modifier = Modifier.padding(innerPadding),
                    onContinueClick = { name ->
                        Log.d("Navigation", "Continue clicked with name: $name")
                        navController.navigate(Routes.home) {
                            popUpTo(Routes.login) {
                                inclusive = true
                            }
                        }
                    }
                )
            }
            composable<Routes.home> {
                Home(modifier = Modifier.padding(innerPadding))
            }
            composable<Routes.history> {
                History(modifier = Modifier.padding(innerPadding))
            }
            composable<Routes.emergency> {
                Emergency(modifier = Modifier.padding(innerPadding))
            }
            composable<Routes.learn> {
                Learn(modifier = Modifier.padding(innerPadding))
            }
        }
    }
}
