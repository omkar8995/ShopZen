package com.tka.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.dao.DataIntegrityViolationException;

import com.tka.model.Customer;
import com.tka.service.CustomerService;

import jakarta.servlet.http.HttpSession;

@Controller
public class CustomerController {

	@Autowired
	CustomerService customerService;

	// 1. Verify Login

	@PostMapping("/verify-login")
	public String verifyLoginCred(String username, String password, Model model, HttpSession session) {

		Customer customer = customerService.verifyLoginCred(username, password);

		if (customer != null) {

			Customer loggedUser = new Customer();

			loggedUser.setId(customer.getId());
			loggedUser.setName(customer.getName());
			loggedUser.setEmail(customer.getEmail());
			loggedUser.setMobile(customer.getMobile());
			loggedUser.setUsername(customer.getUsername());

			session.setAttribute("loggedUser", loggedUser);

			model.addAttribute("msg", username + " : Login successful !!!");

			return "home";
		}

		model.addAttribute("msg", username + " : Login failed !!!");

		return "login";
	}

	// 2. Register Customer

	@PostMapping("/register-customer")
	public String registerCustomer(Customer customer, String confirmPassword, Model model) {

		if (!StringUtils.hasText(customer.getName()) || !StringUtils.hasText(customer.getEmail())
				|| !StringUtils.hasText(customer.getMobile()) || !StringUtils.hasText(customer.getUsername())) {

			model.addAttribute("error", "Please fill all details !!!");

			return "register";
		}

		if (customer.getPassword() == null || !customer.getPassword().equals(confirmPassword)) {

			model.addAttribute("error", "Passwords do not match !!!");

			return "register";
		}

		if (customer.getPassword().length() < 8) {

			model.addAttribute("error", "Password must contain at least 8 characters !!!");

			return "register";
		}

		Customer savedCustomer = customerService.registerCustomer(customer);

		if (savedCustomer != null) {

			model.addAttribute("success", "Registration successful !!! Please Login.");

			return "login";
		}

		model.addAttribute("error", "Username or Email already exists !!!");

		return "register";
	}

	// 3. Update Customer Profile

	@PostMapping("/update-profile")
	public String updateProfile(String name, String email, String mobile, String username, HttpSession session,
			RedirectAttributes redirectAttributes) {

		Customer loggedUser = (Customer) session.getAttribute("loggedUser");

		if (loggedUser == null) {

			return "redirect:/login-page";
		}

		try {

			Customer updatedCustomer = customerService.updateProfile(loggedUser.getId(), name, email, mobile, username);

			// Update Session Information

			loggedUser.setName(updatedCustomer.getName());
			loggedUser.setEmail(updatedCustomer.getEmail());
			loggedUser.setMobile(updatedCustomer.getMobile());
			loggedUser.setUsername(updatedCustomer.getUsername());

			session.setAttribute("loggedUser", loggedUser);

			redirectAttributes.addFlashAttribute("success", "Profile updated successfully !!!");

		} catch (IllegalArgumentException e) {

			redirectAttributes.addFlashAttribute("error", e.getMessage());

		} catch (DataIntegrityViolationException e) {

			redirectAttributes.addFlashAttribute("error", "Username or Email already exists !!!");
		}

		return "redirect:/profile";
	}

	// 4. Logout

	@PostMapping("/logout")
	public String logout(HttpSession session) {

		session.invalidate();

		return "redirect:/login-page";
	}

}