package com.example.v1.physicians

import com.example.v1.global.CreatePersonRequest

data class CreatePhysicianRequest(
    val personRequest: CreatePersonRequest,
    val gmcNumber: String
)
