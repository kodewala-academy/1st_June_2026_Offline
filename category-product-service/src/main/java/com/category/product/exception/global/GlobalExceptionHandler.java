package com.category.product.exception.global;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.category.product.exception.CategoryNotFoundException;
import com.category.product.response.ErrorResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(exception = CategoryNotFoundException.class)
	public ResponseEntity<ErrorResponse> handleException(CategoryNotFoundException e) 
	{
		ErrorResponse errorResponse = new ErrorResponse();
		errorResponse.setError(e.getMessage());
		errorResponse.setStatusCode("CNF-432");
		
		// if category not found exception occured then send the response.
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
	}
	
	

}
