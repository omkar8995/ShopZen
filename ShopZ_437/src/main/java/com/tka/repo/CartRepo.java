package com.tka.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tka.model.CartItem;

@Repository
public interface CartRepo extends JpaRepository<CartItem, Integer> {

	List<CartItem> findByCustomerIdOrderByProductIdAsc(int customerId);

	CartItem findByCustomerIdAndProductId(int customerId, int productId);

	CartItem findByIdAndCustomerId(int id, int customerId);

}