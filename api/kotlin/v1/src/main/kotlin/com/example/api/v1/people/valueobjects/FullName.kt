package com.example.api.v1.people.valueobjects

import com.example.api.v1.exceptions.RequiredDataException

@ConsistentCopyVisibility
data class FullName private constructor(
    val firstName: String,
    val middleName: String?,
    val lastName: String
) {
    companion object {
        fun invoke(
            firstName: String,
            middleName: String?,
            lastName: String
        ): FullName {
            if (firstName.isBlank()) {
                throw RequiredDataException("First name is required.")
            }

            if (lastName.isBlank()) {
                throw RequiredDataException("First name is required.")
            }

            val trimmedFirstName = firstName.trim()
            val trimmedMiddleName = if (middleName.isNullOrBlank()) null
                                    else middleName.trim()
            val trimmedLastName = lastName.trim()

            return FullName(
                firstName = trimmedFirstName,
                middleName = trimmedMiddleName,
                lastName = trimmedLastName
            )
        }
    }
}
