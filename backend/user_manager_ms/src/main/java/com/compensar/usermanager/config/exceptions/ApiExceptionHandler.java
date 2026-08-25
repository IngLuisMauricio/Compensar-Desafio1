package com.compensar.usermanager.config.exceptions;

import jakarta.servlet.http.HttpServletRequest;
import java.time.OffsetDateTime;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ApiExceptionHandler {

    @ExceptionHandler(AuthSessionError.class)
    public ResponseEntity<ApiError> handle_auth(AuthSessionError error, HttpServletRequest request) {
        return build(HttpStatus.UNAUTHORIZED, error.getMessage(), request);
    }

    @ExceptionHandler(RecordNotFound.class)
    public ResponseEntity<ApiError> handle_not_found(RecordNotFound error, HttpServletRequest request) {
        return build(HttpStatus.NOT_FOUND, error.getMessage(), request);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiError> handle_validation(MethodArgumentNotValidException error, HttpServletRequest request) {
        String message = error.getBindingResult().getFieldErrors().stream()
                .findFirst()
                .map(field -> field.getField() + " " + field.getDefaultMessage())
                .orElse("Invalid payload");
        return build(HttpStatus.BAD_REQUEST, message, request);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiError> handle_unexpected(Exception error, HttpServletRequest request) {
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "Internal server error", request);
    }

    private ResponseEntity<ApiError> build(HttpStatus status, String message, HttpServletRequest request) {
        String request_id = request.getHeader("X-Request-ID");
        if (request_id == null || request_id.isBlank()) {
            request_id = "unknown";
        }
        return ResponseEntity.status(status).body(new ApiError(message, request_id, OffsetDateTime.now()));
    }
}
