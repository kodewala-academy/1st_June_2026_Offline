package com.category.product.exception;

public class CategoryNotFoundException extends RuntimeException{
	
	public CategoryNotFoundException(String _msg)
	{
		super(_msg);
	}

}
