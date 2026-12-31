package com.bselzer.ktx.aboutlibraries

import com.mikepenz.aboutlibraries.entity.Developer
import com.mikepenz.aboutlibraries.entity.Library
import com.mikepenz.aboutlibraries.entity.Organization
import kotlin.test.Test
import kotlin.test.assertEquals

class LibraryExtensionTests {
    /** Verifies that developers are preferred for the author. */
    @Test
    fun author_WithDevelopers_JoinsNames() {
        // Arrange
        val library = library(
            developers = listOf(Developer(name = "Foo", organisationUrl = "foo"), Developer(name = "Bar", organisationUrl = "bar")),
            organization = Organization(name = "Organization", url = "url")
        )

        // Act
        val author = library.author

        // Assert
        assertEquals("Foo, Bar", author)
    }

    /** Verifies that the organization name is used when no developers exist. */
    @Test
    fun author_WithoutDevelopers_UsesOrganization() {
        // Arrange
        val library = library(organization = Organization(name = "Organization", url = "url"))

        // Act
        val author = library.author

        // Assert
        assertEquals("Organization", author)
    }

    /** Verifies that an empty author is returned when neither developers nor organization exist. */
    @Test
    fun author_WithoutDevelopersOrOrganization_ReturnsEmpty() {
        // Arrange
        val library = library()

        // Act
        val author = library.author

        // Assert
        assertEquals("", author)
    }

    /** Verifies that duplicates by trimmed name, author, and version are removed while keeping the first. */
    @Test
    fun distinct_RemovesMatchingNameAuthorAndVersion() {
        // Arrange
        val first = library(name = " Foo ", artifactVersion = "1.0", developers = listOf(Developer(name = " Bar ", organisationUrl = "bar")))
        val duplicate = library(name = "Foo", artifactVersion = " 1.0 ", developers = listOf(Developer(name = "Bar", organisationUrl = "bar")))
        val differentVersion = library(name = "Foo", artifactVersion = "2.0", developers = listOf(Developer(name = "Bar", organisationUrl = "bar")))
        val differentAuthor = library(name = "Foo", artifactVersion = "1.0", developers = listOf(Developer(name = "Fizz", organisationUrl = "fizz")))
        val differentName = library(name = "Baz", artifactVersion = "1.0", developers = listOf(Developer(name = "Bar", organisationUrl = "bar")))

        // Act
        val result = listOf(first, duplicate, differentVersion, differentAuthor, differentName).distinct()

        // Assert
        assertEquals(listOf(first, differentVersion, differentAuthor, differentName), result)
    }

    /** Verifies that missing artifact versions are treated the same during deduplication. */
    @Test
    fun distinct_WithoutArtifactVersion_RemovesDuplicates() {
        // Arrange
        val first = library(name = "Foo")
        val duplicate = library(name = " Foo ")

        // Act
        val result = listOf(first, duplicate).distinct()

        // Assert
        assertEquals(listOf(first), result)
    }

    /** Verifies that distinct keys do not collide when concatenated values match. */
    @Test
    fun distinct_WithConcatenationCollision_KeepsBoth() {
        // Arrange
        val first = library(name = "ab", developers = listOf(Developer(name = "c", organisationUrl = "c")))
        val second = library(name = "a", developers = listOf(Developer(name = "bc", organisationUrl = "bc")))

        // Act
        val result = listOf(first, second).distinct()

        // Assert
        assertEquals(listOf(first, second), result)
    }

    /** Verifies that libraries are sorted by name case-insensitively. */
    @Test
    fun sorted_SortsNameCaseInsensitively() {
        // Arrange
        val gamma = library(name = "gamma")
        val alpha = library(name = "Alpha")
        val beta = library(name = "BETA")

        // Act
        val result = listOf(gamma, beta, alpha).sorted()

        // Assert
        assertEquals(listOf(alpha, beta, gamma), result)
    }

    private fun library(
        name: String = "Library",
        artifactVersion: String? = null,
        developers: List<Developer> = emptyList(),
        organization: Organization? = null
    ): Library = Library(
        uniqueId = "$name:$artifactVersion:$organization",
        artifactVersion = artifactVersion,
        name = name,
        description = "",
        website = "",
        developers = developers,
        organization = organization,
        scm = null,
        licenses = emptySet(),
        funding = emptySet(),
        tag = null
    )
}
