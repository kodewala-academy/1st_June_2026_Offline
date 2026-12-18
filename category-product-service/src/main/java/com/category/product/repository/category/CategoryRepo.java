package com.category.product.repository.category;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.category.product.entity.category.CategoryEntity;

@Repository
public interface  CategoryRepo extends CrudRepository<CategoryEntity, Long> 
{

}
