package com.example.v1.global

data class CreatePersonRequest(
    val firstName: String,
    val middleName: String?,
    val lastName: String,
    val identifier: String,
    val email: String,
    val phoneNumber: String,
    val gender: String
) {
    fun getFormattedName(): String {
        if (middleName.isNullOrBlank()) {
            return "$firstName $lastName"
        }
        return "$firstName $middleName $lastName"
    }
}