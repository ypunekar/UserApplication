package com.anz.userapplication

import app.cash.turbine.test
import com.anz.userapplication.domain.GetUsersUseCase
import com.anz.userapplication.domain.User
import com.anz.userapplication.domain.UserRepository
import com.anz.userapplication.domain.util.Resource
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Test
import org.mockito.Mockito.mock
import org.mockito.Mockito.`when`

class GetUsersUseCaseTest {

    private lateinit var repository: UserRepository

    private lateinit var useCase: GetUsersUseCase

    @Before
    fun setup() {

        repository = mock(UserRepository::class.java)

        useCase = GetUsersUseCase(repository)
    }

    @Test
    fun `invoke should return success users from repository`() = runTest {

        // GIVEN
        val users = listOf(
            User(
                id = 1,
                name = "Yogita",
                company = "ANZ",
                email = "Yogita@test.com",
                photo = "image_url",
                phone =""
            )
        )

        `when`(repository.getUsers()).thenReturn(

            flow {

                emit(Resource.Loading)

                emit(Resource.Success(users))
            }
        )


        useCase().test {


            assert(awaitItem() is Resource.Loading)

            assertEquals(
                Resource.Success(users),
                awaitItem()
            )

            awaitComplete()
        }
    }

    @Test
    fun `invoke should return error from repository`() = runTest {


        val errorMessage = "Network Error"

        `when`(repository.getUsers()).thenReturn(

            flow {

                emit(Resource.Loading)

                emit(Resource.Error(errorMessage))
            }
        )


        useCase().test {


            assert(awaitItem() is Resource.Loading)


            assertEquals(
                Resource.Error<List<User>>(errorMessage),
                awaitItem()
            )

            awaitComplete()
        }
    }
}