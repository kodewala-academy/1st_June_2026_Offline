package com.category.product.repository.category;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.category.product.entity.category.CategoryEntity;

@Repository
public interface CategoryRepo extends JpaRepository<CategoryEntity, Long> {
	List<CategoryEntity> findCategoriesByNameContaining(String name); // select * from Categories where name=?

	@Query(value = "select * from categories where name =:name and status =:status", nativeQuery = true)
	List<CategoryEntity> findCategoriesByNameAndStatus(String name, String status);

	 // //	@EntityGraph(attributePaths = { "products" })
	
	@Query(value = "select c from CategoryEntity c JOIN FETCH c.products")
	public List<CategoryEntity> findAllCategories();
}
