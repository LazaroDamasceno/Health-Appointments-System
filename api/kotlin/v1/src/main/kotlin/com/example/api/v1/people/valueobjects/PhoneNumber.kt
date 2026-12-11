package com.example.api.v1.people.valueobjects

import com.example.api.v1.exceptions.InvalidOptionException
import com.example.api.v1.exceptions.RequiredDataException

data class PhoneNumber private constructor(
    val value: String
) {
    companion object {
        private val phoneNumberRegex = Regex("^\\d{11}$")

        fun invoke(phoneNumber: String): PhoneNumber {
            if (phoneNumber.isBlank()) {
                throw RequiredDataException("Phone number is required.")
            }

            val phoneNumberTrimmed = phoneNumber.trim()
            if (!phoneNumberRegex.matches(phoneNumberTrimmed)) {
                throw InvalidOptionException("Phone number is invalid")
            }

            return PhoneNumber(phoneNumberTrimmed)
        }
    }
}
