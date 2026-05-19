package com.anz.userapplication


import com.anz.userapplication.data.UserDto
import com.anz.userapplication.data.toDomain
import junit.framework.TestCase.assertEquals
import org.junit.Test

class UserMapperTest {

    @Test
    fun `toDomain should map UserDto to User correctly`() {

        // GIVEN
        val dto = UserDto(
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

        // WHEN
        val result = dto.toDomain()

        // THEN
        assertEquals(1, result.id)

        assertEquals(
            "Yogita",
            result.name
        )

        assertEquals(
            "Yogita@test.com",
            result.email
        )

        assertEquals(
            "9999999999",
            result.phone
        )

        assertEquals(
            "ANZ",
            result.company
        )

        assertEquals(
            "image_url",
            result.photo
        )
    }
}