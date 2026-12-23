package com.category.product.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.category.product.category.request.CategoryRequest;
import com.category.product.category.service.CategoryService;

@RestController
@RequestMapping("category")
public class CategoryController {
	@Autowired
	CategoryService categoryService;

	@PostMapping("create")
	public String createCategorty(@RequestBody CategoryRequest request) {
		return categoryService.saveCategory(request);
	}

	@GetMapping("find")
	public String findCategories(@RequestParam("name") String name) {
		return categoryService.findCategory(name);
	}

	@GetMapping("findNameStatus")
	public String findCategories(@RequestParam("name") String name, @RequestParam("status") String status) {
		return categoryService.findCategoryByNameStatus(name, status);
	}

	@GetMapping("getAllCat")
	public String getAllCategories() 
	{
		return categoryService.findAllCat();
	}
	
	@GetMapping("getAllCat_V1") 
	public String getAllCategoriesByPages(@RequestParam int pageNumber, @RequestParam int pageSize) 
	{
		return categoryService.findAllCategories(pageNumber, pageSize);
	}
	
	

}
