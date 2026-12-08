package com.tka.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tka.model.CartItem;
import com.tka.model.OrderItem;
import com.tka.model.Product;
import com.tka.model.PurchaseOrder;

import com.tka.repo.CartRepo;
import com.tka.repo.CustomerRepo;
import com.tka.repo.OrderRepo;
import com.tka.repo.ProductRepo;

@Service
public class ShoppingService {

	@Autowired
	CartRepo cartRepo;

	@Autowired
	ProductRepo productRepo;

	@Autowired
	OrderRepo orderRepo;

	@Autowired
	CustomerRepo customerRepo;

	// 1. Add Product To Cart

	@Transactional
	public void addToCart(int customerId, int productId) {

		lockCustomer(customerId);

		Product product = productRepo.findById(productId).orElse(null);

		if (product == null || product.getQuantity() <= 0) {

			throw new IllegalArgumentException("Product is not available.");
		}

		CartItem item = cartRepo.findByCustomerIdAndProductId(customerId, productId);

		if (item == null) {

			item = new CartItem();

			item.setCustomerId(customerId);
			item.setProductId(productId);
			item.setQuantity(1);

		} else {

			if (item.getQuantity() >= product.getQuantity()) {

				throw new IllegalArgumentException("Requested quantity exceeds available stock.");
			}

			item.setQuantity(item.getQuantity() + 1);
		}

		cartRepo.save(item);

		System.out.println("Product added to cart : " + productId);
	}

	// 2. Get All Cart Items

	@Transactional(readOnly = true)
	public List<CartItem> getCartItems(int customerId) {

		List<CartItem> items = cartRepo.findByCustomerIdOrderByProductIdAsc(customerId);

		for (CartItem item : items) {

			Product product = productRepo.findById(item.getProductId()).orElse(null);

			if (product == null) {

				throw new IllegalArgumentException("Product not found.");
			}

			item.setProduct(product);
		}

		return items;
	}

	// 3. Update Cart Quantity

	@Transactional
	public void updateQuantity(int customerId, int cartId, int quantity) {

		lockCustomer(customerId);

		CartItem item = cartRepo.findByIdAndCustomerId(cartId, customerId);

		if (item == null) {

			throw new IllegalArgumentException("Cart item not found.");
		}

		Product product = productRepo.findById(item.getProductId()).orElse(null);

		if (product == null || quantity <= 0 || quantity > product.getQuantity()) {

			throw new IllegalArgumentException("Invalid quantity.");
		}

		item.setQuantity(quantity);

		cartRepo.save(item);

		System.out.println("Cart quantity updated : " + quantity);
	}

	// 4. Remove Product From Cart

	@Transactional
	public void removeFromCart(int customerId, int cartId) {

		lockCustomer(customerId);

		CartItem item = cartRepo.findByIdAndCustomerId(cartId, customerId);

		if (item == null) {

			throw new IllegalArgumentException("Cart item not found.");
		}

		cartRepo.delete(item);

		System.out.println("Cart item removed : " + cartId);
	}

	// 5. Calculate Total Amount

	public BigDecimal calculateTotal(List<CartItem> items) {

		BigDecimal total = BigDecimal.ZERO;

		for (CartItem item : items) {

			total = total.add(item.getSubtotal());
		}

		return total;
	}

	// 6. Get Items For Checkout

	@Transactional(readOnly = true)
	public List<CartItem> getCheckoutItems(int customerId, Integer productId) {

		// Normal cart checkout

		if (productId == null) {

			return getCartItems(customerId);
		}

		// Direct Buy Now checkout

		Product product = productRepo.findById(productId).orElse(null);

		if (product == null || product.getQuantity() <= 0) {

			throw new IllegalArgumentException("Product is not available.");
		}

		CartItem item = new CartItem();

		item.setCustomerId(customerId);
		item.setProductId(productId);
		item.setQuantity(1);
		item.setProduct(product);

		List<CartItem> items = new ArrayList<>();

		items.add(item);

		return items;
	}

	// 7. Place Order

	@Transactional
	public PurchaseOrder placeOrder(int customerId, Integer productId, String address) {

		lockCustomer(customerId);

		if (address == null || address.isBlank() || address.length() > 500) {

			throw new IllegalArgumentException("Please enter a valid delivery address.");
		}

		List<CartItem> cartItems;

		if (productId == null) {

			cartItems = cartRepo.findByCustomerIdOrderByProductIdAsc(customerId);

		} else {

			CartItem item = new CartItem();

			item.setProductId(productId);
			item.setCustomerId(customerId);
			item.setQuantity(1);

			cartItems = new ArrayList<>();

			cartItems.add(item);
		}

		if (cartItems.isEmpty()) {

			throw new IllegalArgumentException("Your cart is empty.");
		}

		PurchaseOrder order = new PurchaseOrder();

		order.setCustomerId(customerId);
		order.setOrderDate(LocalDateTime.now());
		order.setAddress(address.trim());
		order.setStatus("PLACED");
		order.setPaymentMethod("Cash on Delivery");

		BigDecimal total = BigDecimal.ZERO;

		for (CartItem cartItem : cartItems) {

			Product product = productRepo.findByIdForUpdate(cartItem.getProductId());

			if (product == null || cartItem.getQuantity() <= 0 || product.getQuantity() < cartItem.getQuantity()) {

				throw new IllegalArgumentException("Insufficient product stock.");
			}

			OrderItem orderItem = new OrderItem();

			orderItem.setProductId(product.getId());
			orderItem.setProductName(product.getName());
			orderItem.setPrice(product.getPrice());
			orderItem.setQuantity(cartItem.getQuantity());

			order.getItems().add(orderItem);

			total = total.add(orderItem.getSubtotal());

			// Reduce available product stock

			product.setQuantity(product.getQuantity() - cartItem.getQuantity());

			productRepo.save(product);
		}

		order.setTotalAmount(total);

		PurchaseOrder savedOrder = orderRepo.save(order);

		// Empty cart only for normal cart checkout

		if (productId == null) {

			cartRepo.deleteAll(cartItems);
		}

		System.out.println("Order placed successfully : " + savedOrder.getId());

		return savedOrder;
	}

	// 8. Get Customer Order History

	@Transactional(readOnly = true)
	public List<PurchaseOrder> getOrders(int customerId) {

		return orderRepo.findByCustomerIdOrderByIdDesc(customerId);
	}

	// 9. Cancel Order

	@Transactional
	public void cancelOrder(int customerId, int orderId) {

		lockCustomer(customerId);

		PurchaseOrder order = orderRepo.findByIdAndCustomerId(orderId, customerId);

		if (order == null) {

			throw new IllegalArgumentException("Order not found.");
		}

		if ("CANCELLED".equals(order.getStatus())) {

			throw new IllegalArgumentException("This order is already cancelled.");
		}

		if (!"PLACED".equals(order.getStatus())) {

			throw new IllegalArgumentException("This order cannot be cancelled.");
		}

		// Read ordered products in consistent ID order

		List<OrderItem> items = new ArrayList<>(order.getItems());

		items.sort(Comparator.comparingInt(OrderItem::getProductId));

		// Restore product stock

		for (OrderItem item : items) {

			Product product = productRepo.findByIdForUpdate(item.getProductId());

			if (product == null || item.getQuantity() <= 0) {

				throw new IllegalArgumentException("Unable to restore product stock.");
			}

			int updatedQuantity = Math.addExact(product.getQuantity(), item.getQuantity());

			product.setQuantity(updatedQuantity);

			productRepo.save(product);

			System.out.println("Restored product : " + product.getName());

			System.out.println("Updated Stock : " + product.getQuantity());
		}

		// Update order status

		order.setStatus("CANCELLED");

		orderRepo.save(order);

		System.out.println("Order cancelled successfully : " + orderId);
	}

	// 10. Lock Customer During Shopping Operations

	private void lockCustomer(int customerId) {

		if (customerRepo.findByIdForUpdate(customerId) == null) {

			throw new IllegalArgumentException("Customer not found.");
		}
	}

}