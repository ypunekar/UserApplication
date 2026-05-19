package com.anz.userapplication.presentation

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.anz.userapplication.domain.GetUsersUseCase
import com.anz.userapplication.domain.User
import com.anz.userapplication.domain.util.Resource
import com.anz.userapplication.presentation.util.UserNavigationEvent
import com.anz.userapplication.presentation.util.UserUiState
import dagger.hilt.android.lifecycle.HiltViewModel

import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class UserViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase
) : ViewModel() {

    private val _uiState =
        MutableStateFlow<UserUiState>(
            UserUiState.Idle
        )

    val uiState = _uiState.asStateFlow()

    private val _navigation =
        MutableSharedFlow<UserNavigationEvent>()

    val navigation = _navigation.asSharedFlow()

    init {
        getUsers()
    }

    private fun getUsers() {

        viewModelScope.launch {

            getUsersUseCase().collect { result ->

                when (result) {

                     is Resource.Loading -> {
                           _uiState.value =
                               UserUiState.Loading
                       }

                    is Resource.Success -> {
                        _uiState.value =
                            UserUiState.Success(
                                result.data
                            )
                    }

                    is Resource.Error -> {
                        _uiState.value =
                            UserUiState.Error(
                                result.message
                            )
                    }
                }
            }
        }
    }

    fun onUserClick(user: User) {

        viewModelScope.launch {

            _navigation.emit(
                UserNavigationEvent.NavigateToDetail(user)
            )
        }
    }
}