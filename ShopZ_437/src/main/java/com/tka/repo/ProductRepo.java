package com.tka.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import jakarta.persistence.LockModeType;

import com.tka.model.Product;

@Repository
public interface ProductRepo extends JpaRepository<Product, Integer> {

	List<Product> findByCategoryIgnoreCase(String category);

	List<Product> findByNameContainingIgnoreCase(String name);

	List<Product> findByNameContainingIgnoreCaseAndCategoryIgnoreCase(String name, String category);

	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("select p from Product p where p.id = :id")
	Product findByIdForUpdate(@Param("id") int id);

}