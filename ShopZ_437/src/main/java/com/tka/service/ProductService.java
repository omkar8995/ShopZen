package com.tka.service;

import java.math.BigDecimal;
import java.net.URI;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tka.model.Product;
import com.tka.repo.ProductRepo;

@Service
public class ProductService {

	@Autowired
	ProductRepo productRepo;

	// 1. Get All Products

	public List<Product> getAllProducts() {

		return productRepo.findAll();
	}

	// 2. Get Product By ID

	public Product getProductById(int id) {

		return productRepo.findById(id).orElse(null);
	}

	// 3. Search Products

	public List<Product> searchProducts(String keyword) {

		return productRepo.findByNameContainingIgnoreCase(keyword);
	}

	// 4. Get Products By Category

	public List<Product> getProductsByCategory(String category) {

		return productRepo.findByCategoryIgnoreCase(category);
	}

	// 5. Search By Name And Category

	public List<Product> searchByNameAndCategory(String keyword, String category) {

		return productRepo.findByNameContainingIgnoreCaseAndCategoryIgnoreCase(keyword, category);
	}

	// 6. Add or Update Product

	@Transactional
	public Product saveProduct(Integer id, String name, String category, String description, BigDecimal price,
			Integer quantity, String imageUrl) {

		if (name == null || name.isBlank() || category == null || category.isBlank() || description == null
				|| description.isBlank()) {

			throw new IllegalArgumentException("Enter all product details.");
		}

		if (name.length() > 255 || category.length() > 255 || description.length() > 255) {

			throw new IllegalArgumentException("Product details are too long.");
		}

		if (price == null || price.signum() <= 0 || price.scale() > 2
				|| price.compareTo(new BigDecimal("9999999999.99")) > 0 || quantity == null || quantity < 0) {

			throw new IllegalArgumentException("Invalid price or quantity.");
		}

		Product product;

		if (id == null) {

			product = new Product();

		} else {

			product = productRepo.findByIdForUpdate(id);

			if (product == null) {

				throw new IllegalArgumentException("Product not found.");
			}
		}

		// Validate Image URL

		if (imageUrl != null && !imageUrl.isBlank()) {

			imageUrl = imageUrl.trim();

			URI uri = URI.create(imageUrl);

			if (imageUrl.length() > 2048 || !"https".equalsIgnoreCase(uri.getScheme()) || uri.getHost() == null
					|| uri.getUserInfo() != null) {

				throw new IllegalArgumentException("Enter a valid HTTPS image URL.");
			}

			product.setImageUrl(imageUrl);

		} else if (product.getImageData() == null) {

			throw new IllegalArgumentException("Please enter a product image URL.");

		} else {

			product.setImageUrl(null);
		}

		product.setName(name);
		product.setCategory(category);
		product.setDescription(description);
		product.setPrice(price);
		product.setQuantity(quantity);

		Product savedProduct = productRepo.save(product);

		System.out.println(savedProduct);

		return savedProduct;
	}

}