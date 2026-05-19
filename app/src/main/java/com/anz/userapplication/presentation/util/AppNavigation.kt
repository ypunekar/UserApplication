package com.anz.userapplication.presentation.util

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.anz.userapplication.domain.User
import com.anz.userapplication.presentation.compose.UserDetailScreen
import com.anz.userapplication.presentation.compose.UserScreen


@Composable
fun AppNavGraph() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.UserList.route
    ) {

        composable(Screen.UserList.route) {

            UserScreen(
                onNavigate = { user ->

                    navController.currentBackStackEntry
                        ?.savedStateHandle
                        ?.set("user", user)

                    navController.navigate(
                        Screen.UserDetail.route
                    )
                }
            )
        }


        composable(Screen.UserDetail.route) {

            val user =
                navController.previousBackStackEntry
                    ?.savedStateHandle
                    ?.get<User>("user")

            user?.let {

                UserDetailScreen(
                    user = it,
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }
        }
    }
}