<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
	<link rel="icon" type="image/png" href="${pageContext.request.contextPath}/images/logo.png">
	<!DOCTYPE html>
	<html>

	<head>

		<meta charset="UTF-8">
		<meta name="viewport" content="width=device-width, initial-scale=1.0">

		<title>SHOP ZEN| Online Shopping</title>

		<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

	</head>

	<body>

		<nav class="navbar">

			<a href="${pageContext.request.contextPath}/" class="logo">

				<img src="${pageContext.request.contextPath}/images/logo.png" alt="Shop Zen Logo" class="logo-img">

			</a>

			<div class="nav-links">
				<a href="${pageContext.request.contextPath}/">Home</a>
				<a href="${pageContext.request.contextPath}/products">Products</a>
				<a href="${pageContext.request.contextPath}/login-page">Login</a>
				<a href="${pageContext.request.contextPath}/register-page">Register</a>
			</div>

		</nav>

		<div class="sub-navbar">

			<a href="${pageContext.request.contextPath}/products?category=Electronics">
				Electronics
			</a>

			<a href="${pageContext.request.contextPath}/products?category=Fashion">
				Fashion
			</a>

			<a href="${pageContext.request.contextPath}/products?category=Home">
				Home & Kitchen
			</a>

			<a href="${pageContext.request.contextPath}/products?category=Accessories">
				Accessories
			</a>

		</div>

		<section class="hero">

			<h1>Welcome to Shop<span>Zen</span></h1>

			<p>
				Discover amazing products at amazing prices.<br>
				Your favourite online shopping destination.
			</p>

			<div class="hero-buttons">

				<a href="${pageContext.request.contextPath}/products" class="btn">
					Shop Now
				</a>

				<a href="${pageContext.request.contextPath}/register-page" class="btn-secondary">
					Create Account
				</a>

			</div>

		</section>

		<div class="container">

			<h2 class="section-title">Shop by Category</h2>

			<div class="category-grid">

				<div class="category-card">
					<div class="category-icon">📱</div>
					<h3>Electronics</h3>
					<p>Mobiles, laptops and gadgets</p>
					<a href="${pageContext.request.contextPath}/products?category=Electronics">
						Explore Products
					</a>
				</div>

				<div class="category-card">
					<div class="category-icon">👕</div>
					<h3>Fashion</h3>
					<p>Trendy clothes and footwear</p>
					<a href="${pageContext.request.contextPath}/products?category=Fashion">
						Explore Products
					</a>
				</div>

				<div class="category-card">
					<div class="category-icon">🏠</div>
					<h3>Home & Kitchen</h3>
					<p>Everything for your home</p>
					<a href="${pageContext.request.contextPath}/products?category=Home">
						Explore Products
					</a>
				</div>

				<div class="category-card">
					<div class="category-icon">🎧</div>
					<h3>Accessories</h3>
					<p>Headphones and accessories</p>
					<a href="${pageContext.request.contextPath}/products?category=Accessories">
						Explore Products
					</a>
				</div>

			</div>

		</div>

		<section class="features">

			<div class="feature">
				<div class="feature-icon">🚚</div>
				<h3>Fast Delivery</h3>
				<p>Convenient doorstep delivery</p>
			</div>

			<div class="feature">
				<div class="feature-icon">🔒</div>
				<h3>Secure Shopping</h3>
				<p>Shop with confidence</p>
			</div>

			<div class="feature">
				<div class="feature-icon">📦</div>
				<h3>Wide Selection</h3>
				<p>Explore different categories</p>
			</div>

			<div class="feature">
				<div class="feature-icon">💬</div>
				<h3>Customer Support</h3>
				<p>Here to help you</p>
			</div>

		</section>

		<footer class="footer">
			<h2>Shop Zen</h2>
			<p>Your Online Shopping Destination</p>
			<p>&copy; 2026 Shop Zen. All Rights Reserved.</p>
		</footer>

	</body>

	</html>