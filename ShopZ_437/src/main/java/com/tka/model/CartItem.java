package com.tka.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Transient;

import lombok.Data;

@Entity
@Data
@Table(name = "cart_item", uniqueConstraints = @UniqueConstraint(columnNames = { "customer_id", "product_id" }))
public class CartItem {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private int customerId;
	private int productId;
	private int quantity;

	@Transient
	private Product product;

	public CartItem() {
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getCustomerId() {
		return customerId;
	}

	public void setCustomerId(int customerId) {
		this.customerId = customerId;
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public Product getProduct() {
		return product;
	}

	public void setProduct(Product product) {
		this.product = product;
	}

	public BigDecimal getSubtotal() {

		if (product == null) {

			return BigDecimal.ZERO;
		}

		return product.getPrice().multiply(BigDecimal.valueOf(quantity));
	}

	@Override
	public String toString() {

		return "CartItem [id=" + id + ", customerId=" + customerId + ", productId=" + productId + ", quantity="
				+ quantity + "]";
	}

}