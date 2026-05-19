package com.anz.userapplication.data

import com.anz.userapplication.domain.User

fun UserDto.toDomain(): User {

    return User(
        id = id,
        name = name,
        email = email,
        phone = phone,
        company = company,
        photo = photo
    )
}
