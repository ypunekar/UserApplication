package com.anz.userapplication.domain

import com.anz.userapplication.domain.util.Resource
import kotlinx.coroutines.flow.Flow

interface UserRepository {
     fun getUsers(): Flow<Resource<List<User>>>
}