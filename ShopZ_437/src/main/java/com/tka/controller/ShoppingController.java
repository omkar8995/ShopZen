package com.tka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.tka.model.CartItem;
import com.tka.model.Customer;
import com.tka.model.PurchaseOrder;
import com.tka.service.ShoppingService;

import jakarta.servlet.http.HttpSession;

@Controller
public class ShoppingController {

	@Autowired
	ShoppingService shoppingService;

	// 1. Display Cart

	@GetMapping("/cart")
	public String getCartPage(Model model, HttpSession session) {

		Customer customer = getLoggedUser(session);

		if (customer == null) {

			return "redirect:/login-page";
		}

		List<CartItem> cartItems = shoppingService.getCartItems(customer.getId());

		model.addAttribute("cartItems", cartItems);

		model.addAttribute("totalAmount", shoppingService.calculateTotal(cartItems));

		return "cart";
	}

	// 2. Add Product To Cart

	@PostMapping("/add-to-cart")
	public String addToCart(int productId, HttpSession session, RedirectAttributes redirectAttributes) {

		Customer customer = getLoggedUser(session);

		if (customer == null) {

			return "redirect:/login-page";
		}

		try {

			shoppingService.addToCart(customer.getId(), productId);

			redirectAttributes.addFlashAttribute("success", "Product added to cart!");

		} catch (IllegalArgumentException e) {

			redirectAttributes.addFlashAttribute("error", e.getMessage());
		}

		return "redirect:/cart";
	}

	// 3. Update Cart Quantity

	@PostMapping("/update-cart")
	public String updateCart(int cartId, int quantity, HttpSession session, RedirectAttributes redirectAttributes) {

		Customer customer = getLoggedUser(session);

		if (customer == null) {

			return "redirect:/login-page";
		}

		try {

			shoppingService.updateQuantity(customer.getId(), cartId, quantity);

			redirectAttributes.addFlashAttribute("success", "Cart updated successfully!");

		} catch (IllegalArgumentException e) {

			redirectAttributes.addFlashAttribute("error", e.getMessage());
		}

		return "redirect:/cart";
	}

	// 4. Remove Product From Cart

	@PostMapping("/remove-from-cart")
	public String removeFromCart(int cartId, HttpSession session, RedirectAttributes redirectAttributes) {

		Customer customer = getLoggedUser(session);

		if (customer == null) {

			return "redirect:/login-page";
		}

		try {

			shoppingService.removeFromCart(customer.getId(), cartId);

			redirectAttributes.addFlashAttribute("success", "Product removed from cart!");

		} catch (IllegalArgumentException e) {

			redirectAttributes.addFlashAttribute("error", e.getMessage());
		}

		return "redirect:/cart";
	}

	// 5. Buy Now

	@PostMapping("/buy-now")
	public String buyNow(int productId, HttpSession session) {

		Customer customer = getLoggedUser(session);

		if (customer == null) {

			return "redirect:/login-page";
		}

		return "redirect:/checkout?productId=" + productId;
	}

	// 6. Open Checkout Page

	@GetMapping("/checkout")
	public String getCheckoutPage(@RequestParam(name = "productId", required = false) Integer productId, Model model,
			HttpSession session, RedirectAttributes redirectAttributes) {

		Customer customer = getLoggedUser(session);

		if (customer == null) {

			return "redirect:/login-page";
		}

		try {

			List<CartItem> items = shoppingService.getCheckoutItems(customer.getId(), productId);

			if (items.isEmpty()) {

				redirectAttributes.addFlashAttribute("error", "Your cart is empty!");

				return "redirect:/cart";
			}

			model.addAttribute("items", items);

			model.addAttribute("productId", productId);

			model.addAttribute("totalAmount", shoppingService.calculateTotal(items));

			return "checkout";

		} catch (IllegalArgumentException e) {

			redirectAttributes.addFlashAttribute("error", e.getMessage());

			return "redirect:/products";
		}
	}

	// 7. Place Order

	@PostMapping("/place-order")
	public String placeOrder(@RequestParam(name = "productId", required = false) Integer productId, String address,
			HttpSession session, RedirectAttributes redirectAttributes) {

		Customer customer = getLoggedUser(session);

		if (customer == null) {

			return "redirect:/login-page";
		}

		try {

			PurchaseOrder order = shoppingService.placeOrder(customer.getId(), productId, address);

			redirectAttributes.addFlashAttribute("success", "Order placed successfully! Order ID: " + order.getId());

			return "redirect:/orders";

		} catch (IllegalArgumentException e) {

			redirectAttributes.addFlashAttribute("error", e.getMessage());

			if (productId != null) {

				return "redirect:/checkout?productId=" + productId;
			}

			return "redirect:/checkout";
		}
	}

	// 8. Display My Orders

	@GetMapping("/orders")
	public String getOrdersPage(Model model, HttpSession session) {

		Customer customer = getLoggedUser(session);

		if (customer == null) {

			return "redirect:/login-page";
		}

		List<PurchaseOrder> orders = shoppingService.getOrders(customer.getId());

		model.addAttribute("orders", orders);

		return "orders";
	}

	// 9. Cancel Order

	@PostMapping("/cancel-order")
	public String cancelOrder(@RequestParam("orderId") int orderId, HttpSession session,
			RedirectAttributes redirectAttributes) {

		Customer customer = getLoggedUser(session);

		if (customer == null) {

			return "redirect:/login-page";
		}

		try {

			shoppingService.cancelOrder(customer.getId(), orderId);

			redirectAttributes.addFlashAttribute("success", "Order #" + orderId + " cancelled successfully!");

		} catch (IllegalArgumentException e) {

			redirectAttributes.addFlashAttribute("error", e.getMessage());

		} catch (ArithmeticException e) {

			redirectAttributes.addFlashAttribute("error", "Unable to restore product stock.");
		}

		return "redirect:/orders";
	}

	// 10. Get Logged In Customer

	private Customer getLoggedUser(HttpSession session) {

		return (Customer) session.getAttribute("loggedUser");
	}

}