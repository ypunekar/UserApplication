package com.anz.userapplication.presentation.util

import com.anz.userapplication.domain.User

sealed class UserNavigationEvent {

    data class NavigateToDetail(
        val user: User
    ) : UserNavigationEvent()
}