<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

	<%@ taglib prefix="c" uri="jakarta.tags.core" %>

		<!DOCTYPE html>
		<html>

		<head>

			<meta charset="UTF-8">
			<meta name="viewport" content="width=device-width, initial-scale=1.0">

			<title>Login | Shop Zen</title>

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

					<a href="${pageContext.request.contextPath}/register-page">
						Register
					</a>

				</div>

			</nav>

			<div class="auth-container">

				<div class="auth-card">

					<h1>Sign In</h1>

					<p class="subtitle">
						Welcome back! Login to your account.
					</p>

					<c:if test="${not empty msg}">

						<div class="error-message">

							<c:out value="${msg}" />

						</div>

					</c:if>

					<c:if test="${not empty success}">

						<div class="success-message">

							<c:out value="${success}" />

						</div>

					</c:if>

					<form action="${pageContext.request.contextPath}/verify-login" method="post">

						<div class="form-group">

							<label for="username">Username</label>

							<input type="text" id="username" name="username" placeholder="Enter your username"
								autocomplete="username" required>

						</div>

						<div class="form-group">

							<label for="password">Password</label>

							<input type="password" id="password" name="password" placeholder="Enter your password"
								autocomplete="current-password" required>

						</div>

						<button type="submit" class="btn btn-full">
							Login
						</button>

					</form>

					<div class="auth-bottom">

						New to Shop Zen?

						<a href="${pageContext.request.contextPath}/register-page">
							Register here
						</a>

					</div>

				</div>

			</div>

			<footer class="footer">

				<p>&copy; 2026 Shop Zen. All Rights Reserved.</p>

			</footer>

		</body>

		</html>