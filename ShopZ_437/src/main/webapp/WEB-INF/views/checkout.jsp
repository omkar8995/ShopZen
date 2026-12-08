<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

	<%@ taglib prefix="c" uri="jakarta.tags.core" %>
		<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

			<!DOCTYPE html>
			<html>

			<head>

				<meta charset="UTF-8">
				<meta name="viewport" content="width=device-width, initial-scale=1.0">

				<title>Checkout | Shop Zen</title>

				<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

				<link rel="icon" href="${pageContext.request.contextPath}/images/logo.png">

			</head>

			<body>

				<%@ include file="shop-nav.jspf" %>

					<main class="container">

						<h1 class="section-title">Checkout</h1>

						<c:if test="${not empty error}">

							<div class="error-message">
								<c:out value="${error}" />
							</div>

						</c:if>

						<div class="profile-card">

							<h2>Customer Details</h2>

							<div class="profile-row">

								<span class="profile-label">Full Name</span>

								<span>
									<c:out value="${sessionScope.loggedUser.name}" />
								</span>

							</div>

							<div class="profile-row">

								<span class="profile-label">Mobile Number</span>

								<span>
									<c:out value="${sessionScope.loggedUser.mobile}" />
								</span>

							</div>

							<div class="profile-row">

								<span class="profile-label">Email</span>

								<span>
									<c:out value="${sessionScope.loggedUser.email}" />
								</span>

							</div>

							<br><br>

							<h2>Order Items</h2>

							<c:forEach var="item" items="${items}">

								<div class="profile-row">

									<div>

										<strong>
											<c:out value="${item.product.name}" />
										</strong>

										<p>Quantity: ${item.quantity}</p>

									</div>

									<span>

										₹
										<fmt:formatNumber value="${item.subtotal}" minFractionDigits="2"
											maxFractionDigits="2" />

									</span>

								</div>

							</c:forEach>

							<br><br>

							<form action="${pageContext.request.contextPath}/place-order" method="post">

								<c:if test="${not empty productId}">

									<input type="hidden" name="productId" value="${productId}">

								</c:if>

								<h2>Delivery Address</h2>

								<br>

								<div class="form-group">

									<label>Complete Delivery Address</label>

									<textarea name="address" rows="5" maxlength="500"
										placeholder="House number, building, street, area, city, state and PIN code"
										style="width:100%; padding:12px; border:1px solid #aaaaaa; border-radius:5px; font-family:inherit;"
										required></textarea>

								</div>

								<br>

								<h2>Payment Method</h2>

								<br>

								<div class="success-message">

									Cash on Delivery (COD)

								</div>

								<p>
									Pay when your order is delivered.
									This application currently demonstrates COD order placement.
								</p>

								<br>

								<div class="profile-row">

									<span class="profile-label">Delivery Charges</span>

									<span>Free</span>

								</div>

								<div class="profile-row">

									<span class="profile-label">Total Amount</span>

									<span class="price">

										₹
										<fmt:formatNumber value="${totalAmount}" minFractionDigits="2"
											maxFractionDigits="2" />

									</span>

								</div>

								<br>

								<button type="submit" class="btn btn-orange btn-full">

									Place Order

								</button>

							</form>

						</div>

					</main>

					<footer class="footer">

						<h2>Shop Zen</h2>

						<p>&copy; 2026 Shop Zen. All Rights Reserved.</p>

					</footer>

			</body>

			</html>