package com.retail.auth.exception;

import javax.naming.directory.InvalidAttributeIdentifierException;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.retail.auth.pojo.Error;

@ControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(value=InvalidAttributeIdentifierException.class)
	public ResponseEntity<?> InvalidArgumentException(InvalidAttributeIdentifierException exception) {
		
		return  ResponseEntity.status(HttpStatus.BAD_REQUEST)
				.body(new Error("InvalidArgument ",400));
		
		
	}
	
	@ExceptionHandler(value=Exception.class)
	public ResponseEntity<?> handleException(Exception exception) {
		System.err.println("Exception occurred: "+exception.getMessage());
		return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
				.body(new Error("UnExpected error ",500));
	}
	
	
	@ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<?> handleBadCredentials(BadCredentialsException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new Error("Invalid username or password", 401));
    }
	
	@ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<?> handleAuthenticationException(AuthenticationException ex) {
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                .body(new Error("Authentication failed", 401));
    }
	
	@ExceptionHandler(RuntimeException.class)
    public ResponseEntity<?> handleRuntimeException(RuntimeException ex) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new Error("Runtime exception ", 400));
    }
}
