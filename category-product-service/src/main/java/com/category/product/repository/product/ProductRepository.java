package com.category.product.repository.product;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.category.product.entity.product.ProductEntity;

@Repository
public interface ProductRepository extends CrudRepository<ProductEntity, Long> 
{

}
