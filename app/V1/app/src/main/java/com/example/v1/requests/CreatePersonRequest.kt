package com.example.v1.requests

data class CreatePersonRequest(
    val firstName: String,
    val middleName: String?,
    val lastName: String,
    val identifier: String,
    val email: String,
    val phoneNumber: String,
    val gender: String
)