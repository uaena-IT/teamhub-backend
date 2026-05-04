package com.teamhub.teamhub.config;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(RuntimeException.class)
    public Map<String, String> handleRuntimeException(RuntimeException e) {
        return Map.of("message", e.getMessage());
    }

    @ExceptionHandler(AccessDeniedException.class)
    public Map<String, String> handleAccessDenied(AccessDeniedException e) {
        return Map.of("message", "无权操作");
    }

    @ExceptionHandler(AuthenticationException.class)
    public Map<String, String> handleAuthentication(AuthenticationException e) {
        return Map.of("message", "未登录或登录已过期");
    }
}
