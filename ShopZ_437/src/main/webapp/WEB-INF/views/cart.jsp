<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

	<%@ taglib prefix="c" uri="jakarta.tags.core" %>
		<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

			<!DOCTYPE html>
			<html>

			<head>

				<meta charset="UTF-8">
				<meta name="viewport" content="width=device-width, initial-scale=1.0">

				<title>Shopping Cart | Shop Zen</title>

				<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

				<link rel="icon" href="${pageContext.request.contextPath}/images/logo.png">

			</head>

			<body>

				<%@ include file="shop-nav.jspf" %>

					<main class="container">

						<h1 class="section-title">Shopping Cart</h1>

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

							<c:when test="${not empty cartItems}">

								<div class="product-grid">

									<c:forEach var="item" items="${cartItems}">

										<div class="product-card">

											<div class="product-image">

												<c:choose>

													<c:when test="${not empty item.product.imageUrl}">

														<img src="<c:out value='${item.product.imageUrl}'/>"
															alt="<c:out value='${item.product.name}'/>"
															referrerpolicy="no-referrer" loading="lazy">

													</c:when>

													<c:when test="${not empty item.product.imageType}">

														<img src="${pageContext.request.contextPath}/product-image/${item.productId}"
															alt="<c:out value='${item.product.name}'/>">

													</c:when>

													<c:otherwise>

														📦

													</c:otherwise>

												</c:choose>

											</div>

											<p class="product-category">

												<c:out value="${item.product.category}" />

											</p>

											<h3>

												<c:out value="${item.product.name}" />

											</h3>

											<p class="product-description">

												<c:out value="${item.product.description}" />

											</p>

											<p class="price">

												₹
												<fmt:formatNumber value="${item.product.price}" minFractionDigits="2"
													maxFractionDigits="2" />

											</p>

											<p class="stock">

												Available Stock: ${item.product.quantity}

											</p>

											<c:if test="${item.quantity > item.product.quantity}">

												<div class="error-message">

													Selected quantity exceeds available stock.

												</div>

											</c:if>

											<form action="${pageContext.request.contextPath}/update-cart" method="post">

												<input type="hidden" name="cartId" value="${item.id}">

												<div class="form-group">

													<label>Quantity</label>

													<input type="number" name="quantity" value="${item.quantity}"
														min="1" required>

												</div>

												<button class="btn btn-full" type="submit">

													Update Quantity

												</button>

											</form>

											<br>

											<p>

												<strong>Subtotal:</strong>

												₹
												<fmt:formatNumber value="${item.subtotal}" minFractionDigits="2"
													maxFractionDigits="2" />

											</p>

											<br>

											<form action="${pageContext.request.contextPath}/remove-from-cart"
												method="post">

												<input type="hidden" name="cartId" value="${item.id}">

												<button type="submit" class="btn btn-orange btn-full">

													Remove From Cart

												</button>

											</form>

										</div>

									</c:forEach>

								</div>

								<br><br>

								<div class="profile-card">

									<h2>Order Summary</h2>

									<br>

									<div class="profile-row">

										<span class="profile-label">

											Total Amount

										</span>

										<span class="price">

											₹
											<fmt:formatNumber value="${totalAmount}" minFractionDigits="2"
												maxFractionDigits="2" />

										</span>

									</div>

									<div class="profile-actions">

										<a href="${pageContext.request.contextPath}/products" class="btn">

											Continue Shopping

										</a>

										<a href="${pageContext.request.contextPath}/checkout" class="btn btn-orange">

											Proceed to Checkout

										</a>

									</div>

								</div>

							</c:when>

							<c:otherwise>

								<div class="empty-message">

									<h2>Your Cart is Empty</h2>

									<p>

										Add your favourite products to the shopping cart.

									</p>

									<br>

									<a href="${pageContext.request.contextPath}/products" class="btn">

										Shop Now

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