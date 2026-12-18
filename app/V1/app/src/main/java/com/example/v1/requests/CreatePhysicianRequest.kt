package com.example.v1.requests

data class CreatePhysicianRequest(
    val personRequest: CreatePersonRequest,
    val gmcNumber: String
)
