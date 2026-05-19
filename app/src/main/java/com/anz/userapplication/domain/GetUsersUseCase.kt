package com.anz.userapplication.domain

import com.anz.userapplication.domain.util.Resource
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class GetUsersUseCase @Inject constructor(
    private val repository: UserRepository
) {

    operator fun invoke(): Flow<Resource<List<User>>> {

        return repository.getUsers()
    }
}
