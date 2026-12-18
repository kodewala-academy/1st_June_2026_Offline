package com.category.product.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.category.product.category.request.CategoryRequest;
import com.category.product.category.service.CategoryService;

@RestController
@RequestMapping("category")
public class CategoryController 
{
	@Autowired
	CategoryService categoryService;

	@PostMapping("create")
	public String createCategorty(@RequestBody CategoryRequest request) {
		return categoryService.saveCategory(request);
	}
}
