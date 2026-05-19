package com.anz.userapplication.presentation.util

import com.anz.userapplication.domain.User



sealed class UserUiState {

    data object Idle : UserUiState()

    data object Loading : UserUiState()

    data class Success(
        val users: List<User>
    ) : UserUiState()

    data class Error(
        val message: String
    ) : UserUiState()
}