package com.example.api.v1.people.valueobjects

import com.example.api.v1.exceptions.InvalidFormatException
import com.example.api.v1.exceptions.RequiredDataException
import java.util.Locale

@ConsistentCopyVisibility
data class Identifier private constructor(
    val value: String
) {
    companion object {
        private val idPattern = Regex("^[A-Z]{2}\\d{11}[A-Z]$")

        fun invoke(identifier: String): Identifier {
            if (identifier.isBlank()) {
                throw RequiredDataException("Identifier is required.")
            }

            val trimmedIdentifier = identifier.trim()
            if (!idPattern.matches(trimmedIdentifier)) {
                throw InvalidFormatException("Identifier is invalid.")
            }

            val normalizedIdentifier = trimmedIdentifier.uppercase(Locale.getDefault())
            return Identifier(normalizedIdentifier)
        }
    }
}