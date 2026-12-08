
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

	<%@ taglib prefix="c" uri="jakarta.tags.core" %>
		<link rel="icon" type="image/png" href="${pageContext.request.contextPath}/images/logo.png">
		<!DOCTYPE html>
		<html>

		<head>

			<meta charset="UTF-8">
			<meta name="viewport" content="width=device-width, initial-scale=1.0">

			<title>Home | Shop Zen</title>

			<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

		</head>

		<body>

			<nav class="navbar">

				<a href="${pageContext.request.contextPath}/" class="logo">

					<img src="${pageContext.request.contextPath}/images/logo.png" alt="Shop Zen Logo" class="logo-img">

				</a>

				<form class="search-bar" action="${pageContext.request.contextPath}/products" method="get">

					<input type="text" name="keyword" placeholder="Search Shop Zen">

					<button type="submit">Search</button>

				</form>

				<div class="nav-links">
					<a href="${pageContext.request.contextPath}/home" class="logo">

						<img src="${pageContext.request.contextPath}/images/logo.png" alt="Shop Zen Logo"
							class="logo-img">
						<a href="${pageContext.request.contextPath}/cart">
							Cart
						</a>

						<a href="${pageContext.request.contextPath}/orders">
							My Orders
						</a>
					</a>
					<a href="${pageContext.request.contextPath}/home">
						Home
					</a>

					<a href="${pageContext.request.contextPath}/products">
						Products
					</a>

					<a href="${pageContext.request.contextPath}/profile">
						Profile
					</a>

					<form action="${pageContext.request.contextPath}/logout" method="post">

						<button class="btn" type="submit">
							Logout
						</button>

					</form>

				</div>

			</nav>

			<div class="sub-navbar">

				<a href="${pageContext.request.contextPath}/products">
					All Products
				</a>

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

			<main class="container">

				<c:if test="${not empty msg}">

					<div class="success-message">
						<c:out value="${msg}" />
					</div>

				</c:if>

				<section class="welcome-banner">

					<h1>
						Welcome,
						<c:out value="${sessionScope.loggedUser.username}" />!
					</h1>

					<p>
						Explore our latest products and exciting deals.
						Find everything you need in one place.
					</p>

					<a href="${pageContext.request.contextPath}/products" class="btn">
						Start Shopping
					</a>

				</section>

				<h2 class="section-title">Explore Our Categories</h2>

				<div class="category-grid">

					<div class="category-card">
						<div class="category-icon">💻</div>
						<h3>Electronics</h3>
						<p>Laptops, smartphones and gadgets</p>
						<a href="${pageContext.request.contextPath}/products?category=Electronics">
							View Products
						</a>
					</div>

					<div class="category-card">
						<div class="category-icon">👟</div>
						<h3>Fashion</h3>
						<p>Clothing, shoes and more</p>
						<a href="${pageContext.request.contextPath}/products?category=Fashion">
							View Products
						</a>
					</div>

					<div class="category-card">
						<div class="category-icon">🎧</div>
						<h3>Accessories</h3>
						<p>Discover useful accessories</p>
						<a href="${pageContext.request.contextPath}/products?category=Accessories">
							View Products
						</a>
					</div>

					<div class="category-card">
						<div class="category-icon">🏠</div>
						<h3>Home & Kitchen</h3>
						<p>Upgrade your home</p>
						<a href="${pageContext.request.contextPath}/products?category=Home">
							View Products
						</a>
					</div>

				</div>

			</main>

			<footer class="footer">
				<h2>Shop Zen</h2>
				<p>&copy; 2026 Shop Zen. All Rights Reserved.</p>
			</footer>

			<%@ include file="chatbot.jspf" %>

		</body>

		</html>