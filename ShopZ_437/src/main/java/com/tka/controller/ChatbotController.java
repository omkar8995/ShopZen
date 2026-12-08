
package com.tka.controller;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Comparator;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tka.model.Product;
import com.tka.repo.ProductRepo;

@RestController
@RequestMapping("/api/chat")
public class ChatbotController {

    @Autowired
    private ProductRepo productRepo;

    @PostMapping
    public Map<String, Object> chat(@RequestBody Map<String, String> request) {

        String message = request.getOrDefault("message", "").trim();
        String input = message.toLowerCase(Locale.ROOT);

        Map<String, Object> response = new LinkedHashMap<>();
        List<Product> products = new ArrayList<>();

        String answer;

        if (message.isBlank()) {

            answer = "Please type a message so I can help you.";

        } else if (input.matches(".*\\b(hi|hello|hey)\\b.*")
                || input.contains("good morning")
                || input.contains("good evening")) {

            answer = "Hello! Welcome to ShopZen. How can I help you today?";

        } else if (containsAny(input, "thank", "thanks")) {

            answer = "You're welcome! Happy shopping with ShopZen.";

        } else if (containsAny(input, "delivery", "shipping", "deliver")) {

            answer = "To check your order and its delivery information, please open My Orders after logging in. The latest order information available in your account will be displayed there.";

        } else if (containsAny(input, "cancel", "cancellation")) {

            answer = "To check whether your order can be cancelled, open My Orders and look for the Cancel option beside that order.";

        } else if (containsAny(input, "return", "refund", "exchange")) {

            answer = "For return or refund information, please check your order details and the support information available on ShopZen. Return availability may depend on your order.";

        } else if (containsAny(input, "payment", "pay", "cash", "online")) {

            answer = "Please check the payment options shown during checkout. The available payment methods are displayed there.";

        } else if (containsAny(input, "order", "my orders", "track")) {

            answer = "You can view your purchases from the My Orders section. Please log in to your ShopZen account first.";

        } else if (containsAny(input, "contact", "support", "help")) {

            answer = "I'm here to help! You can ask me about products, orders, delivery, returns or payments. You can also check the support information available on the ShopZen website.";

        } else if (containsAny(input, "product", "products", "shopping",
                "recommend", "show me", "find", "search")) {

            products = searchProducts(input);

            if (products.isEmpty()) {
                answer = "I couldn't find matching products. Try a product name or category such as Electronics, Fashion, Home or Accessories.";
            } else {
                answer = "Here are some products I found in ShopZen:";
            }

        } else {

            products = searchProducts(input);

            if (products.isEmpty()) {
                answer = "Sorry, I didn't understand that. You can ask me about products, orders, delivery, returns or payments.";
            } else {
                answer = "I found these matching products for you:";
            }
        }

        response.put("answer", answer);
        response.put("products", products.stream()
                .map(this::convertProduct)
                .collect(Collectors.toList()));

        return response;
    }

    private List<Product> searchProducts(String input) {

        List<Product> products = new ArrayList<>();

        // Search by product category
        if (input.contains("electronics")) {
            products = productRepo.findByCategoryIgnoreCase("Electronics");

        } else if (input.contains("fashion")) {
            products = productRepo.findByCategoryIgnoreCase("Fashion");

        } else if (input.contains("accessories")) {
            products = productRepo.findByCategoryIgnoreCase("Accessories");

        } else if (input.contains("home") || input.contains("kitchen")) {
            products = productRepo.findByCategoryIgnoreCase("Home");

        } else {

            // Remove common chatbot words before searching by product name
            String keyword = input
                    .replace("show me", "")
                    .replace("find", "")
                    .replace("search", "")
                    .replace("products", "")
                    .replace("product", "")
                    .replace("recommend", "")
                    .replace("please", "")
                    .replace("i want", "")
                    .replace("looking for", "")
                    .replace("do you have", "")
                    .trim();

            if (!keyword.isBlank()) {

                products = productRepo.findByNameContainingIgnoreCase(keyword);

            } else {

                products = productRepo.findAll()
                        .stream()
                        .sorted(Comparator.comparingInt(Product::getId).reversed())
                        .limit(5)
                        .collect(Collectors.toList());
            }
        }

        // Return a maximum of five products
        return products.stream().limit(5).collect(Collectors.toList());
    }

    private Map<String, Object> convertProduct(Product product) {

        Map<String, Object> item = new LinkedHashMap<>();

        item.put("id", product.getId());
        item.put("name", product.getName());
        item.put("category", product.getCategory());
        item.put("price", product.getPrice());
        item.put("quantity", product.getQuantity());
        item.put("imageUrl", product.getImageUrl());

        return item;
    }

    private boolean containsAny(String message, String... words) {

        for (String word : words) {

            if (message.contains(word)) {
                return true;
            }
        }

        return false;
    }
}
