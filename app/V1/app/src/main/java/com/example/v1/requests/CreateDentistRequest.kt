package com.example.v1.requests

data class CreateDentistRequest(
    val personRequest: CreatePersonRequest,
    val gdcNumber: String
)
