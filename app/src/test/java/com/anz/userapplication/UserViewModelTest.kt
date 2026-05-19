package com.anz.userapplication

import app.cash.turbine.test
import com.anz.userapplication.domain.GetUsersUseCase
import com.anz.userapplication.domain.User
import com.anz.userapplication.domain.util.Resource
import com.anz.userapplication.presentation.util.UserNavigationEvent
import com.anz.userapplication.presentation.util.UserUiState
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`
import com.anz.userapplication.presentation.UserViewModel

@OptIn(ExperimentalCoroutinesApi::class)
class UserViewModelTest {

    private lateinit var viewModel: UserViewModel

    private lateinit var getUsersUseCase: GetUsersUseCase

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {

        Dispatchers.setMain(testDispatcher)

        getUsersUseCase = mock(GetUsersUseCase::class.java)
    }

    @After
    fun tearDown() {

        Dispatchers.resetMain()
    }

    @Test
    fun `getUsers success should update uiState with success`() = runTest {


        val users = listOf(
            User(
                id = 1,
                name = "Yogita",
                company = "ANZ",
                email = "Yogita@test.com",
                photo = "image_url",
                phone = ""
            )
        )

        `when`(getUsersUseCase.invoke()).thenReturn(

            flow {

                emit(Resource.Loading)

                emit(Resource.Success(users))
            }
        )


        viewModel = UserViewModel(getUsersUseCase)

        advanceUntilIdle()


        assertEquals(
            UserUiState.Success(users),
            viewModel.uiState.value
        )
    }

    @Test
    fun `getUsers error should update uiState with error`() = runTest {


        val errorMessage = "Something went wrong"

        `when`(getUsersUseCase.invoke()).thenReturn(

            flow {

                emit(Resource.Loading)

                emit(Resource.Error(errorMessage))
            }
        )


        viewModel = UserViewModel(getUsersUseCase)

        advanceUntilIdle()


        assertEquals(
            UserUiState.Error(errorMessage),
            viewModel.uiState.value
        )
    }

    @Test
    fun `onUserClick should emit navigation event`() = runTest {

        val user = User(
            id = 1,
            name = "Yogita",
            company = "ANZ",
            email = "Yogita@test.com",
            photo = "image_url",
            phone = ""
        )

        `when`(getUsersUseCase.invoke()).thenReturn(
            flow { }
        )

        viewModel = UserViewModel(getUsersUseCase)

        viewModel.navigation.test {


            viewModel.onUserClick(user)

            val event = awaitItem()

            assertEquals(
                UserNavigationEvent.NavigateToDetail(user),
                event
            )

            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `loading state should be emitted first`() = runTest {


        `when`(getUsersUseCase.invoke()).thenReturn(

            flow {

                emit(Resource.Loading)
            }
        )

        viewModel = UserViewModel(getUsersUseCase)

        advanceUntilIdle()


        assertEquals(
            UserUiState.Loading,
            viewModel.uiState.value
        )
    }
}