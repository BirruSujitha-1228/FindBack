package com.findback.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(ItemNotFoundException.class)
	public ResponseEntity<ApiErrorResponse> handleItemNotFound(
	        ItemNotFoundException ex) {

	    ApiErrorResponse errorResponse = new ApiErrorResponse(
	            HttpStatus.NOT_FOUND.value(),
	            ex.getMessage()
	    );

	    return ResponseEntity
	            .status(HttpStatus.NOT_FOUND)
	            .body(errorResponse);
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiErrorResponse> handleValidationError(
	        MethodArgumentNotValidException ex) {

	    String message = "Validation failed";

	    if (ex.getBindingResult().getFieldError() != null) {
	        message = ex.getBindingResult()
	                .getFieldError()
	                .getDefaultMessage();
	    }

	    ApiErrorResponse errorResponse = new ApiErrorResponse(
	            HttpStatus.BAD_REQUEST.value(),
	            message
	    );

	    return ResponseEntity
	            .status(HttpStatus.BAD_REQUEST)
	            .body(errorResponse);
	}
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ApiErrorResponse> handleIllegalArgument(
	        IllegalArgumentException ex) {

	    ApiErrorResponse errorResponse = new ApiErrorResponse(
	            HttpStatus.BAD_REQUEST.value(),
	            ex.getMessage()
	    );

	    return ResponseEntity
	            .status(HttpStatus.BAD_REQUEST)
	            .body(errorResponse);
	}
	
}
