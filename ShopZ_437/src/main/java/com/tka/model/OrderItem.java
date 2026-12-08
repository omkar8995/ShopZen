package com.tka.model;

import java.math.BigDecimal;

import jakarta.persistence.Embeddable;
import jakarta.persistence.Column;

import lombok.Data;

@Embeddable
@Data
public class OrderItem {

	private int productId;
	private String productName;

	@Column(precision = 12, scale = 2)
	private BigDecimal price;

	private int quantity;

	public OrderItem() {
	}

	public int getProductId() {
		return productId;
	}

	public void setProductId(int productId) {
		this.productId = productId;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public BigDecimal getPrice() {
		return price;
	}

	public void setPrice(BigDecimal price) {
		this.price = price;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public BigDecimal getSubtotal() {

		return price.multiply(BigDecimal.valueOf(quantity));
	}

	@Override
	public String toString() {

		return "OrderItem [productId=" + productId + ", productName=" + productName + ", price=" + price + ", quantity="
				+ quantity + "]";
	}

}