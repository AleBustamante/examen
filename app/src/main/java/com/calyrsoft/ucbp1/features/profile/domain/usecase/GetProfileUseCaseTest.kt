package com.calyrsoft.ucbp1.features.profile.domain.usecase

import com.calyrsoft.ucbp1.features.profile.domain.model.*
import com.calyrsoft.ucbp1.features.profile.domain.repository.IProfileRepository
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

class GetProfileUseCaseTest {

    private lateinit var repository: IProfileRepository
    private lateinit var getProfileUseCase: GetProfileUseCase

    @Before
    fun setUp() {
        repository = mockk()
        getProfileUseCase = GetProfileUseCase(repository)
    }

    @Test
    fun `invoke should return success result when repository returns success`() = runTest {
        // Arrange
        val fakeProfile = ProfileModel(
            name = ProfileName("Homer Simpson"),
            email = ProfileEmail("homer@test.com"),
            cellphone = ProfileCellphone("555-1234"),
            pathUrl = ProfileUrl("https://example.com/homer.png"),
            summary = ProfileSummary("Nuclear safety inspector.")
        )
        coEvery { repository.fetchData() } returns Result.success(fakeProfile)

        // Act
        val result = getProfileUseCase.invoke()

        // Assert
        assertTrue(result.isSuccess)
        assertEquals(fakeProfile, result.getOrNull())
    }

    @Test
    fun `invoke should return failure result when repository returns failure`() = runTest {
        // Arrange
        val exception = RuntimeException("Could not fetch data")
        coEvery { repository.fetchData() } returns Result.failure(exception)

        // Act
        val result = getProfileUseCase.invoke()

        // Assert
        assertTrue(result.isFailure)
        assertEquals(exception, result.exceptionOrNull())
    }
}