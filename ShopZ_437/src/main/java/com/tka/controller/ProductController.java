package com.tka.controller;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.tka.model.Customer;
import com.tka.model.Product;
import com.tka.service.ProductService;

import jakarta.servlet.http.HttpSession;

@Controller
public class ProductController {

	@Autowired
	ProductService productService;

	@Value("${amz.admin.customer-id:0}")
	int adminCustomerId;

	// 1. Display All Products

	@GetMapping("/products")
	public String getAllProducts(String keyword, String category, Model model, HttpSession session) {

		List<Product> products;

		if (keyword != null && !keyword.isBlank() && category != null && !category.isBlank()) {

			products = productService.searchByNameAndCategory(keyword, category);

		} else if (keyword != null && !keyword.isBlank()) {

			products = productService.searchProducts(keyword);

		} else if (category != null && !category.isBlank()) {

			products = productService.getProductsByCategory(category);

		} else {

			products = productService.getAllProducts();
		}

		model.addAttribute("products", products);
		model.addAttribute("keyword", keyword);
		model.addAttribute("category", category);
		model.addAttribute("isAdmin", isAdmin(session));

		return "products";
	}

	// 2. Display Previously Uploaded Images

	@GetMapping("/product-image/{id}")
	public ResponseEntity<byte[]> getProductImage(@PathVariable("id") int id) {

		Product product = productService.getProductById(id);

		if (product == null || product.getImageData() == null || product.getImageType() == null) {

			return ResponseEntity.notFound().build();
		}

		return ResponseEntity.ok().contentType(MediaType.parseMediaType(product.getImageType()))
				.header("X-Content-Type-Options", "nosniff").body(product.getImageData());
	}

	// 3. Admin Product Management Page

	@GetMapping("/admin/products")
	public String manageProducts(@RequestParam(name = "id", required = false) Integer id, Model model,
			HttpSession session) {

		if (session.getAttribute("loggedUser") == null) {

			return "redirect:/login-page";
		}

		if (!isAdmin(session)) {

			throw new ResponseStatusException(HttpStatus.FORBIDDEN);
		}

		if (id != null) {

			Product product = productService.getProductById(id);

			if (product == null) {

				throw new ResponseStatusException(HttpStatus.NOT_FOUND);
			}

			model.addAttribute("editing", product);
		}

		model.addAttribute("products", productService.getAllProducts());

		model.addAttribute("categories", List.of("Electronics", "Fashion", "Home", "Accessories"));

		model.addAttribute("isAdmin", true);

		return "admin-products";
	}

	// 4. Save or Update Product

	@PostMapping("/admin/save-product")
	public String saveProduct(@RequestParam(name = "id", required = false) Integer id, String name, String category,
			String description, BigDecimal price, Integer quantity, String imageUrl, HttpSession session,
			RedirectAttributes redirectAttributes) {

		if (session.getAttribute("loggedUser") == null) {

			return "redirect:/login-page";
		}

		if (!isAdmin(session)) {

			throw new ResponseStatusException(HttpStatus.FORBIDDEN);
		}

		try {

			productService.saveProduct(id, name, category, description, price, quantity, imageUrl);

			redirectAttributes.addFlashAttribute("success", "Product saved successfully!");

			return "redirect:/admin/products";

		} catch (IllegalArgumentException e) {

			redirectAttributes.addFlashAttribute("error", e.getMessage());

			if (id != null) {

				return "redirect:/admin/products?id=" + id;
			}

			return "redirect:/admin/products";
		}
	}

	// 5. Check Administrator

	private boolean isAdmin(HttpSession session) {

		Customer customer = (Customer) session.getAttribute("loggedUser");

		if (customer != null && adminCustomerId > 0) {

			return customer.getId() == adminCustomerId;
		}

		return false;
	}

}