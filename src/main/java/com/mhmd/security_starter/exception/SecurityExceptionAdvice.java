package com.mhmd.security_starter.exception;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import org.apache.tomcat.websocket.AuthenticationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.nio.file.AccessDeniedException;
import java.util.HashMap;
import java.util.Map;


@RestControllerAdvice
public class SecurityExceptionAdvice {

    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<?> expiredToken(){
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(error("TOKEN_EXPIRED", "Token has expired"));
    }
    @ExceptionHandler(JwtException.class)
    public ResponseEntity<?> invalidToken(){
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(error("INVALID_TOKEN", "invalid token"));
    }
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<?> unauthorized(){
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(error("UNAUTHORIZED", "authentication required"));
    }
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<?> forbidden(){
        return ResponseEntity.status(HttpStatus.FORBIDDEN)
                .body(error("FORBIDDEN", "access denied"));
    }

    private Map<String, String> error(String code, String msg) {
        Map<String, String> map = new HashMap<>();
        map.put("error", code);
        map.put("message", msg);
        return map;
    }
}
