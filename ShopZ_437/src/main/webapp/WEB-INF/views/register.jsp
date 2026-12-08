<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

	<%@ taglib prefix="c" uri="jakarta.tags.core" %>

		<!DOCTYPE html>
		<html>

		<head>

			<meta charset="UTF-8">
			<meta name="viewport" content="width=device-width, initial-scale=1.0">

			<title>Register | Shop Zen</title>

			<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

			<link rel="icon" type="image/png" href="${pageContext.request.contextPath}/images/logo.png">

		</head>

		<body>

			<nav class="navbar">

				<a href="${pageContext.request.contextPath}/" class="logo">

					<img src="${pageContext.request.contextPath}/images/logo.png" alt="AMZ Kart Logo" class="logo-img">

				</a>

				<div class="nav-links">

					<a href="${pageContext.request.contextPath}/">
						Home
					</a>

					<a href="${pageContext.request.contextPath}/login-page">
						Login
					</a>

				</div>

			</nav>

			<div class="auth-container">

				<div class="auth-card">

					<h1>Create Account</h1>

					<p class="subtitle">
						Start your shopping journey today.
					</p>

					<c:if test="${not empty error}">

						<div class="error-message">

							<c:out value="${error}" />

						</div>

					</c:if>

					<form action="${pageContext.request.contextPath}/register-customer" method="post">

						<div class="form-group">

							<label for="name">Full Name</label>

							<input type="text" id="name" name="name" placeholder="Enter your full name"
								autocomplete="name" required>

						</div>

						<div class="form-group">

							<label for="email">Email Address</label>

							<input type="email" id="email" name="email" placeholder="Enter your email"
								autocomplete="email" required>

						</div>

						<div class="form-group">

							<label for="mobile">Mobile Number</label>

							<input type="tel" id="mobile" name="mobile" placeholder="Enter mobile number"
								pattern="[0-9]{10}" autocomplete="tel" required>

						</div>

						<div class="form-group">

							<label for="username">Username</label>

							<input type="text" id="username" name="username" placeholder="Choose a username"
								autocomplete="username" required>

						</div>

						<div class="form-group">

							<label for="password">Password</label>

							<input type="password" id="password" name="password" placeholder="Create a password"
								autocomplete="new-password" minlength="8" required>

						</div>

						<div class="form-group">

							<label for="confirmPassword">
								Confirm Password
							</label>

							<input type="password" id="confirmPassword" name="confirmPassword"
								placeholder="Re-enter password" autocomplete="new-password" required>

						</div>

						<button type="submit" class="btn btn-full">
							Create Account
						</button>

					</form>

					<div class="auth-bottom">

						Already have an account?

						<a href="${pageContext.request.contextPath}/login-page">
							Sign In
						</a>

					</div>

				</div>

			</div>

			<footer class="footer">

				<p>&copy; 2026 Shop Zen. All Rights Reserved.</p>

			</footer>

		</body>

		</html>