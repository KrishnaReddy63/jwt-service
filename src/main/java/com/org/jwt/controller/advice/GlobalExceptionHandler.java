package com.org.jwt.controller.advice;

import com.org.jwt.response.GlobalResponse;
import io.jsonwebtoken.ExpiredJwtException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = {ExpiredJwtException.class})
    public ResponseEntity<GlobalResponse<Object>> handelExpiredJwtException(ExpiredJwtException ex) {
        GlobalResponse<Object> objectGlobalResponse = new GlobalResponse<>();
        objectGlobalResponse.setData(new ArrayList<>());
        objectGlobalResponse.setMessage("JWT token has expired. please login and try");
        objectGlobalResponse.setHttpStatus(HttpStatus.UNAUTHORIZED.value());
        return new ResponseEntity<>(objectGlobalResponse, HttpStatus.UNAUTHORIZED);
    }
}
