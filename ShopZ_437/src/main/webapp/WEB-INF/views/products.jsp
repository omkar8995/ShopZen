<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

	<%@ taglib prefix="c" uri="jakarta.tags.core" %>
		<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

			<!DOCTYPE html>
			<html>

			<head>

				<meta charset="UTF-8">
				<meta name="viewport" content="width=device-width, initial-scale=1.0">

				<title>Products | Shop Zen</title>

				<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

				<link rel="icon" href="${pageContext.request.contextPath}/images/logo.png">

			</head>

			<body>

				<%@ include file="shop-nav.jspf" %>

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
							Home &amp; Kitchen
						</a>

						<a href="${pageContext.request.contextPath}/products?category=Accessories">
							Accessories
						</a>

					</div>

					<main class="container">

						<h1 class="section-title">All Products</h1>

						<p class="section-description">
							Discover our collection of products.
						</p>

						<c:if test="${not empty success}">

							<div class="success-message">
								<c:out value="${success}" />
							</div>

						</c:if>

						<c:if test="${not empty error}">

							<div class="error-message">
								<c:out value="${error}" />
							</div>

						</c:if>

						<c:choose>

							<c:when test="${not empty products}">

								<div class="product-grid">

									<c:forEach var="product" items="${products}">

										<div class="product-card">

											<div class="product-image">

												<c:choose>

													<c:when test="${not empty product.imageUrl}">

														<img src="<c:out value='${product.imageUrl}'/>"
															alt="<c:out value='${product.name}'/>"
															referrerpolicy="no-referrer" loading="lazy">

													</c:when>

													<c:when test="${not empty product.imageType}">

														<img src="${pageContext.request.contextPath}/product-image/${product.id}"
															alt="<c:out value='${product.name}'/>">

													</c:when>

													<c:otherwise>

														<c:choose>

															<c:when test="${product.category == 'Electronics'}">
																💻
															</c:when>

															<c:when test="${product.category == 'Fashion'}">
																👕
															</c:when>

															<c:when test="${product.category == 'Accessories'}">
																🎧
															</c:when>

															<c:when test="${product.category == 'Home'}">
																🏠
															</c:when>

															<c:otherwise>
																📦
															</c:otherwise>

														</c:choose>

													</c:otherwise>

												</c:choose>

											</div>

											<p class="product-category">

												<c:out value="${product.category}" />

											</p>

											<h3>

												<c:out value="${product.name}" />

											</h3>

											<p class="product-description">

												<c:out value="${product.description}" />

											</p>

											<p class="price">

												₹
												<fmt:formatNumber value="${product.price}" minFractionDigits="2"
													maxFractionDigits="2" />

											</p>

											<c:choose>

												<c:when test="${product.quantity > 0}">

													<p class="stock">

														In Stock: ${product.quantity}

													</p>

													<div class="product-actions">

														<form action="${pageContext.request.contextPath}/add-to-cart"
															method="post">

															<input type="hidden" name="productId" value="${product.id}">

															<button type="submit" class="btn btn-full">

																Add to Cart

															</button>

														</form>

														<form action="${pageContext.request.contextPath}/buy-now"
															method="post">

															<input type="hidden" name="productId" value="${product.id}">

															<button type="submit" class="btn btn-orange btn-full">

																Buy Now

															</button>

														</form>

													</div>

												</c:when>

												<c:otherwise>

													<p class="error-message">

														Out of Stock

													</p>

												</c:otherwise>

											</c:choose>

										</div>

									</c:forEach>

								</div>

							</c:when>

							<c:otherwise>

								<div class="empty-message">

									<h2>No Products Found</h2>

									<p>No matching products are currently available.</p>

									<br>

									<a href="${pageContext.request.contextPath}/products" class="btn">

										View All Products

									</a>

								</div>

							</c:otherwise>

						</c:choose>

					</main>

					<footer class="footer">

						<h2>Shop Zen</h2>

						<p>&copy; 2026 Shop Zen. All Rights Reserved.</p>

					</footer>

			</body>

			</html>