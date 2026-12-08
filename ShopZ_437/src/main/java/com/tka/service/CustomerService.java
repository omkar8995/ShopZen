package com.tka.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.transaction.annotation.Transactional;

import com.tka.model.Customer;
import com.tka.repo.CustomerRepo;

@Service
public class CustomerService {

	@Autowired
	CustomerRepo customerRepo;

	BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

	// 1. Register Customer

	public Customer registerCustomer(Customer customer) {

		Customer existingCustomer = customerRepo.findByUsername(customer.getUsername());

		if (existingCustomer != null) {

			return null;
		}

		Customer existingEmail = customerRepo.findByEmail(customer.getEmail());

		if (existingEmail != null) {

			return null;
		}

		customer.setId(0);

		customer.setPassword(encoder.encode(customer.getPassword()));

		Customer savedCustomer = customerRepo.save(customer);

		System.out.println(savedCustomer);

		return savedCustomer;
	}

	// 2. Verify Login Credentials

	public Customer verifyLoginCred(String username, String password) {

		Customer customer = customerRepo.findByUsername(username);

		if (customer != null && password != null) {

			if (encoder.matches(password, customer.getPassword())) {

				System.out.println(customer);

				return customer;
			}
		}

		return null;
	}

	// 3. Update Customer Profile

	@Transactional
	public Customer updateProfile(int id, String name, String email, String mobile, String username) {

		Customer customer = customerRepo.findByIdForUpdate(id);

		if (customer == null) {

			throw new IllegalArgumentException("Customer not found.");
		}

		if (name == null || name.isBlank() || email == null || email.isBlank() || mobile == null || mobile.isBlank()
				|| username == null || username.isBlank()) {

			throw new IllegalArgumentException("Please enter all details.");
		}

		name = name.trim();
		email = email.trim();
		mobile = mobile.trim();
		username = username.trim();

		if (name.length() > 255 || email.length() > 255 || username.length() > 255) {

			throw new IllegalArgumentException("Profile details are too long.");
		}

		if (!email.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {

			throw new IllegalArgumentException("Enter a valid email address.");
		}

		if (!mobile.matches("[0-9]{10}")) {

			throw new IllegalArgumentException("Enter a valid 10-digit mobile number.");
		}

		// Check Duplicate Username

		Customer existingUsername = customerRepo.findByUsername(username);

		if (existingUsername != null && existingUsername.getId() != id) {

			throw new IllegalArgumentException("Username already exists.");
		}

		// Check Duplicate Email

		Customer existingEmail = customerRepo.findByEmail(email);

		if (existingEmail != null && existingEmail.getId() != id) {

			throw new IllegalArgumentException("Email already exists.");
		}

		// Update Customer Details

		customer.setName(name);
		customer.setEmail(email);
		customer.setMobile(mobile);
		customer.setUsername(username);

		Customer updatedCustomer = customerRepo.save(customer);

		System.out.println("Profile updated successfully !!!");

		System.out.println(updatedCustomer);

		return updatedCustomer;
	}

}