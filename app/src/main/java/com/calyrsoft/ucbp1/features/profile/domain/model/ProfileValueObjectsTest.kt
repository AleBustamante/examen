package com.calyrsoft.ucbp1.features.profile.domain.model

import org.junit.Assert.assertEquals
import org.junit.Test

class ProfileValueObjectsTest {

    @Test
    fun `ProfileName should create with valid name`() {
        val name = ProfileName("John Doe")
        assertEquals("John Doe", name.value)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `ProfileName should throw error with blank name`() {
        ProfileName("  ")
    }

    @Test
    fun `ProfileEmail should create with valid email`() {
        val email = ProfileEmail("test@example.com")
        assertEquals("test@example.com", email.value)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `ProfileEmail should throw error with invalid email`() {
        ProfileEmail("invalid-email")
    }

    @Test
    fun `ProfileUrl should create with valid url`() {
        val url = ProfileUrl("https://example.com/image.jpg")
        assertEquals("https://example.com/image.jpg", url.value)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `ProfileUrl should throw error with invalid url`() {
        ProfileUrl("ftp://invalid-url")
    }

    @Test
    fun `ProfileSummary should create with valid summary`() {
        val summary = ProfileSummary("This is a summary.")
        assertEquals("This is a summary.", summary.value)
    }

    @Test(expected = IllegalArgumentException::class)
    fun `ProfileSummary should throw error if summary is too long`() {
        val longText = "a".repeat(201)
        ProfileSummary(longText)
    }
}