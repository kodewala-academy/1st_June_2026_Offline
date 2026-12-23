package com.category.product.response;

public class ErrorResponse {

	private String statusCode;

	public String getStatusCode() {
		return statusCode;
	}

	public void setStatusCode(String status) {
		this.statusCode = status;
	}

	public String getError() {
		return error;
	}

	public void setError(String error) {
		this.error = error;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	private String error;
	private String message;
 

}