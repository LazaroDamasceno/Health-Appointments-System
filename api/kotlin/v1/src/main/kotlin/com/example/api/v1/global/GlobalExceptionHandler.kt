package com.example.api.v1.global

import com.example.api.v1.exceptions.InvalidFormatException
import com.example.api.v1.exceptions.InvalidOptionException
import com.example.api.v1.exceptions.RequiredDataException
import org.springframework.http.HttpStatus
import org.springframework.http.ProblemDetail
import org.springframework.web.bind.annotation.ExceptionHandler
import org.springframework.web.bind.annotation.RestControllerAdvice

@RestControllerAdvice
class GlobalExceptionHandler {
    @ExceptionHandler(
        RequiredDataException::class,
        InvalidOptionException::class,
        InvalidFormatException::class
    )
    fun code404Exceptions(rte: RuntimeException): ProblemDetail {
        val problemDetail = ProblemDetail.forStatusAndDetail(
            HttpStatus.BAD_REQUEST,
            rte.message
        )
        problemDetail.title = "Bad Request Error"
        return problemDetail
    }
}
