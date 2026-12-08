package com.tka.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

import jakarta.servlet.http.HttpSession;

@Controller
public class ShopZController {

	// 1. Index Page

	@GetMapping("/")
	public String getIndexPage() {

		return "index";
	}

	// 2. Login Page

	@GetMapping("/login-page")
	public String getLoginPage() {

		return "login";
	}

	// 3. Register Page

	@GetMapping("/register-page")
	public String getRegisterPage() {

		return "register";
	}

	// 4. Home Page

	@GetMapping("/home")
	public String getHomePage(HttpSession session) {

		if (session.getAttribute("loggedUser") == null) {

			return "redirect:/login-page";
		}

		return "home";
	}

	// 5. Profile Page

	@GetMapping("/profile")
	public String getProfilePage(HttpSession session) {

		if (session.getAttribute("loggedUser") == null) {

			return "redirect:/login-page";
		}

		return "profile";
	}

}