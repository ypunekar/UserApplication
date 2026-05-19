package com.anz.userapplication.presentation.util

sealed class Screen(val route: String) {

    data object UserList :
        Screen("user_list")

    data object UserDetail :
        Screen("user_detail")
}