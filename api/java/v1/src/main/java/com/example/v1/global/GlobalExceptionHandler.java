package com.example.v1.global;

import com.example.v1.exceptions.InvalidFormatException;
import com.example.v1.exceptions.InvalidOptionException;
import com.example.v1.exceptions.RequiredDataException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({
            RequiredDataException.class,
            InvalidOptionException.class,
            InvalidFormatException.class
    })
    ProblemDetail code404Exceptions(RuntimeException rte) {
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                HttpStatus.BAD_REQUEST,
                rte.getMessage()
        );
        problemDetail.setTitle("Bad Request Error");
        return problemDetail;
    }
}
