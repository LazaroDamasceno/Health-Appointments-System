package com.example.v1.physicians

import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface PhysicianApiService {
    @POST("api/physicians")
    suspend fun createPhysician(@Body request: CreatePhysicianRequest): Response<Unit>
}
