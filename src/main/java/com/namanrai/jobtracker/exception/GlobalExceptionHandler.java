package com.namanrai.jobtracker.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    ResponseEntity<ErrorResponse> notFound(
            ResourceNotFoundException ex,
            HttpServletRequest r) {

        return build(HttpStatus.NOT_FOUND, ex.getMessage(), r, null);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<ErrorResponse> validation(
            MethodArgumentNotValidException ex,
            HttpServletRequest r) {

        var errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .collect(Collectors.toMap(
                        e -> e.getField(),
                        e -> e.getDefaultMessage() == null
                                ? "Invalid value"
                                : e.getDefaultMessage(),
                        (a, b) -> a
                ));

        return build(
                HttpStatus.BAD_REQUEST,
                "Request validation failed.",
                r,
                errors
        );
    }

    @ExceptionHandler(IllegalArgumentException.class)
    ResponseEntity<ErrorResponse> bad(
            IllegalArgumentException ex,
            HttpServletRequest r) {

        return build(
                HttpStatus.BAD_REQUEST,
                ex.getMessage(),
                r,
                null
        );
    }

    @ExceptionHandler(Exception.class)
    ResponseEntity<ErrorResponse> generic(
            Exception ex,
            HttpServletRequest r) {

        return build(
                HttpStatus.INTERNAL_SERVER_ERROR,
                "An unexpected error occurred. Please try again later.",
                r,
                null
        );
    }

    private ResponseEntity<ErrorResponse> build(
            HttpStatus s,
            String m,
            HttpServletRequest r,
            java.util.Map<String, String> v) {

        return ResponseEntity
                .status(s)
                .body(new ErrorResponse(
                        LocalDateTime.now(),
                        s.value(),
                        s.getReasonPhrase(),
                        m,
                        r.getRequestURI(),
                        v
                ));
    }
}