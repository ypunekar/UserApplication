package com.anz.userapplication.data

import com.anz.userapplication.domain.User
import com.anz.userapplication.domain.UserRepository
import com.anz.userapplication.domain.util.Resource
import jakarta.inject.Inject
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn

class UserRepositoryImpl @Inject constructor(
    private val api: UserApiService,
    private val networkHelper: NetworkHelper
) : UserRepository {

    override fun getUsers(): Flow<Resource<List<User>>> = flow {

        emit(Resource.Loading)

        // Internet Check
        if (!networkHelper.isInternetAvailable()) {

            emit(
                Resource.Error(
                    "No Internet Connection"
                )
            )

            return@flow
        }


        try {

            val users = api.getUsers()
                .map { it.toDomain() }

            emit(Resource.Success(users))

        } catch (e: Exception) {

            emit(
                Resource.Error(
                    e.message ?: "Unknown Error"
                )
            )
        }
    }.flowOn(Dispatchers.IO)
}