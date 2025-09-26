package com.calyrsoft.ucbp1.features.profile.domain.model

import org.junit.Assert.assertEquals
import org.junit.Test

class ProfileModelTest {

    @Test
    fun `ProfileModel should be created with valid value objects`() {
        // Arrange
        val name = ProfileName("Homer Simpson")
        val email = ProfileEmail("homer@test.com")
        val cellphone = ProfileCellphone("555-1234")
        val pathUrl = ProfileUrl("https://example.com/homer.png")
        val summary = ProfileSummary("Inspector de seguridad nuclear.")

        // Act
        val profileModel = ProfileModel(
            pathUrl = pathUrl,
            name = name,
            email = email,
            cellphone = cellphone,
            summary = summary
        )

        // Assert
        assertEquals(name, profileModel.name)
        assertEquals(email, profileModel.email)
        assertEquals(cellphone, profileModel.cellphone)
        assertEquals(pathUrl, profileModel.pathUrl)
        assertEquals(summary, profileModel.summary)
    }
}
