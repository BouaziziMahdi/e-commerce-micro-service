package com.mahdibou.aiAgent.handler;

import com.mahdibou.aiAgent.dto.ChatResponse;
import feign.FeignException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.retry.NonTransientAiException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(FeignException.Unauthorized.class)
    public ResponseEntity<ChatResponse> handleUnauthorized(FeignException.Unauthorized ex) {
        log.error("Unauthorized error", ex);
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new ChatResponse("Authentication is required to access this resource."));
    }

    @ExceptionHandler(FeignException.Forbidden.class)
    public ResponseEntity<ChatResponse> handleForbidden(FeignException.Forbidden ex) {
        log.error("Forbidden error", ex);
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(new ChatResponse("You are not allowed to access this resource."));
    }

    @ExceptionHandler(FeignException.NotFound.class)
    public ResponseEntity<ChatResponse> handleNotFound(FeignException.NotFound ex) {
        log.error("Not found error", ex);
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ChatResponse("The requested resource was not found."));
    }

    @ExceptionHandler(NonTransientAiException.class)
    public ResponseEntity<ChatResponse> handleAiException(NonTransientAiException ex) {
        log.error("AI model error", ex);
        return ResponseEntity.status(HttpStatus.BAD_GATEWAY)
                .body(new ChatResponse("The AI model is currently unavailable or misconfigured."));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ChatResponse> handleGeneric(Exception ex) {
        log.error("Unexpected error", ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ChatResponse("An unexpected error occurred. Please try again later."));
    }
}