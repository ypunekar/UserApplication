package com.anz.userapplication

import app.cash.turbine.test
import com.anz.userapplication.data.NetworkHelper
import com.anz.userapplication.data.UserApiService
import com.anz.userapplication.data.UserDto
import com.anz.userapplication.data.UserRepositoryImpl
import com.anz.userapplication.domain.util.Resource
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`

class UserRepositoryImplTest {

    private lateinit var api: UserApiService

    private lateinit var repository: UserRepositoryImpl

    private lateinit var networkHelper: NetworkHelper

    @Before
    fun setup() {

        api = mock(UserApiService::class.java)

        repository = UserRepositoryImpl(api,networkHelper)
    }

    @Test
    fun `getUsers should emit loading and success`() = runTest {

        // GIVEN
        val dtoList = listOf(

            UserDto(
                id = 1,
                name = "Yogita",
                company = "ANZ",
                username = "yogita123",
                email = "Yogita@test.com",
                address = "Pune",
                zip = "411033",
                state = "Maharashtra",
                country = "India",
                phone = "9999999999",
                photo = "image_url"
            )
        )

        `when`(api.getUsers()).thenReturn(dtoList)

        // WHEN + THEN
        repository.getUsers().test {

            // Loading State
            assert(awaitItem() is Resource.Loading)

            // Success State
            val success = awaitItem()

            assert(success is Resource.Success)

            val data =
                (success as Resource.Success).data

            assertEquals(
                "Yogita",
                data[0].name
            )

            assertEquals(
                "ANZ",
                data[0].company
            )

            awaitComplete()
        }
    }

    @Test
    fun `getUsers should emit error when api fails`() = runTest {

        // GIVEN
        val errorMessage = "Network Error"

        `when`(api.getUsers()).thenThrow(
            RuntimeException(errorMessage)
        )

        // WHEN + THEN
        repository.getUsers().test {

            // Loading
            assert(awaitItem() is Resource.Loading)

            // Error
            val error = awaitItem()

            assert(error is Resource.Error)

            assertEquals(
                errorMessage,
                (error as Resource.Error).message
            )

            awaitComplete()
        }
    }
}