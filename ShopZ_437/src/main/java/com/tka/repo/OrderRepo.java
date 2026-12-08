package com.tka.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.tka.model.PurchaseOrder;

@Repository
public interface OrderRepo extends JpaRepository<PurchaseOrder, Integer> {

	List<PurchaseOrder> findByCustomerIdOrderByIdDesc(int customerId);

	PurchaseOrder findByIdAndCustomerId(int id, int customerId);

}