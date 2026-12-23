package com.category.product.category.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.category.product.category.request.CategoryRequest;
import com.category.product.entity.category.CategoryEntity;
import com.category.product.entity.product.ProductEntity;
import com.category.product.exception.CategoryNotFoundException;
import com.category.product.repository.category.CategoryRepo;
import com.category.product.request.ProductRequest;

@Service
public class CategoryService {

	@Autowired
	CategoryRepo categoryRepo;

	public String saveCategory(CategoryRequest categoryRequest) {
		CategoryEntity categoryEntity = new CategoryEntity();

		categoryEntity.setName(categoryRequest.getName());
		categoryEntity.setStatus(categoryRequest.getStatus());
		categoryEntity.setCat_desc(categoryRequest.getCat_desc());

		List<ProductRequest> products = categoryRequest.getProducts();

		List<ProductEntity> productForEntity = new ArrayList<ProductEntity>();

		for (ProductRequest productReq : products) {

			ProductEntity entity = new ProductEntity();

			entity.setName(productReq.getName());
			entity.setProd_desc(productReq.getProd_desc());
			entity.setPrice(productReq.getPrice());
			entity.setStatus(productReq.getStatus());

			// IMPORTANT: Set the parent category
			entity.setCategory(categoryEntity);

			productForEntity.add(entity);
		}

		categoryEntity.setProducts(productForEntity);

		CategoryEntity response = categoryRepo.save(categoryEntity);
		String message = null;
		if (response.getId() > 0) {
			message = " category create for " + response.getProducts().size() + " product and category id is "
					+ response.getId();
			System.out.println(message);
		}
		return message;
	}

	public String findCategory(String name) throws CategoryNotFoundException {

		List<CategoryEntity> categories = categoryRepo.findCategoriesByNameContaining(name);
		int totalCategories = 0;
		for (CategoryEntity categoryEntity : categories) {
			System.out.println(categoryEntity.getId());
			System.out.println(categoryEntity.getName());
			totalCategories = totalCategories + 1;
		}
		
		if(totalCategories ==0)
		{
			 throw new CategoryNotFoundException(" Category not found : "+name);
		}
		
		return "Found total categories " + totalCategories;
	}

	public String findCategoryByNameStatus(String name, String status) {

		List<CategoryEntity> categories = categoryRepo.findCategoriesByNameAndStatus(name, status);
		int totalCategories = 0;
		for (CategoryEntity categoryEntity : categories) {
			System.out.println(categoryEntity.getId());
			System.out.println(categoryEntity.getName());
			totalCategories = totalCategories + 1;
		}
		return "Found total categories " + totalCategories;
	}

	public String findAllCat() {
		String response = null;

		// List<CategoryEntity> categories = (List<CategoryEntity>)
		// categoryRepo.findAll();

		List<CategoryEntity> categories = (List<CategoryEntity>) categoryRepo.findAllCategories();

		if (categories.size() > 0) {

			for (CategoryEntity categoryEntity : categories) {
				long id = categoryEntity.getId();
				String name = categoryEntity.getName();

				System.out.println("=========================================");
				System.out.println(" category id " + id + " , Category name : " + name);
				System.out.println("=========================================");

				List<ProductEntity> products = categoryEntity.getProducts();

				for (ProductEntity product : products) {
					System.out.println(" product --> " + product.getName() + " , " + product.getStatus() + " , "
							+ product.getId());
				}

			}

			response = "Found categories";
		}
		return response;
	}

	public String findAllCategories(int pageNumber, int pageSize) {
		Pageable pageable = PageRequest.of(pageNumber, pageSize);

		Page<CategoryEntity> result = categoryRepo.findAll(pageable);

		for (CategoryEntity categoryEntity : result) {
			System.out.println(
					categoryEntity.getId() + " , " + categoryEntity.getName() + " , " + categoryEntity.getStatus());
		}

		return " received data";
	}

}
