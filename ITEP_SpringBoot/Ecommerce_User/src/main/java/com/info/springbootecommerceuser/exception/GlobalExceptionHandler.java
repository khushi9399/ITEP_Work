package com.info.springbootecommerceuser.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.info.springbootEcommerce.exception.UnauthorizedException;

@RestControllerAdvice
public class GlobalExceptionHandler{
    
	@ExceptionHandler(UnauthorizedException.class)
	public ResponseEntity<String> handlerUnauthorized(Exception e){
		e.printStackTrace();
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
	}
}
