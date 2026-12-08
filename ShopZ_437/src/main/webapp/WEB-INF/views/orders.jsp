<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

	<%@ taglib prefix="c" uri="jakarta.tags.core" %>
		<%@ taglib prefix="fmt" uri="jakarta.tags.fmt" %>

			<!DOCTYPE html>
			<html>

			<head>

				<meta charset="UTF-8">

				<meta name="viewport" content="width=device-width, initial-scale=1.0">

				<title>My Orders | Shop Zen</title>

				<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

				<link rel="icon" href="${pageContext.request.contextPath}/images/logo.png">

			</head>

			<body>

				<%@ include file="shop-nav.jspf" %>

					<main class="container">

						<h1 class="section-title">My Orders</h1>

						<p class="section-description">
							View and manage your purchased products.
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

							<c:when test="${not empty orders}">

								<c:forEach var="order" items="${orders}">

									<div class="profile-card">

										<h2>Order #${order.id}</h2>

										<br>

										<!-- Order Date -->

										<div class="profile-row">

											<span class="profile-label">
												Order Date
											</span>

											<span>

												<c:out value="${order.orderDate}" />

											</span>

										</div>

										<!-- Order Status -->

										<div class="profile-row">

											<span class="profile-label">
												Order Status
											</span>

											<c:choose>

												<c:when test="${order.status == 'PLACED'}">

													<span style="color:green; font-weight:bold;">

														ORDER PLACED

													</span>

												</c:when>

												<c:when test="${order.status == 'CANCELLED'}">

													<span style="color:red; font-weight:bold;">

														ORDER CANCELLED

													</span>

												</c:when>

												<c:otherwise>

													<span>

														<c:out value="${order.status}" />

													</span>

												</c:otherwise>

											</c:choose>

										</div>

										<!-- Payment Method -->

										<div class="profile-row">

											<span class="profile-label">
												Payment Method
											</span>

											<span>

												<c:out value="${order.paymentMethod}" />

											</span>

										</div>

										<!-- Delivery Address -->

										<div class="profile-row">

											<span class="profile-label">
												Delivery Address
											</span>

											<span>

												<c:out value="${order.address}" />

											</span>

										</div>

										<br>

										<!-- Purchased Products -->

										<h3>Purchased Products</h3>

										<c:forEach var="item" items="${order.items}">

											<div class="profile-row">

												<div>

													<strong>

														<c:out value="${item.productName}" />

													</strong>

													<p>
														Quantity: ${item.quantity}
													</p>

													<p>

														Unit Price:

														₹
														<fmt:formatNumber value="${item.price}" minFractionDigits="2"
															maxFractionDigits="2" />

													</p>

												</div>

												<span>

													₹
													<fmt:formatNumber value="${item.subtotal}" minFractionDigits="2"
														maxFractionDigits="2" />

												</span>

											</div>

										</c:forEach>

										<!-- Total Amount -->

										<div class="profile-row">

											<span class="profile-label">
												Original Order Total
											</span>

											<span class="price">

												₹
												<fmt:formatNumber value="${order.totalAmount}" minFractionDigits="2"
													maxFractionDigits="2" />

											</span>

										</div>

										<br>

										<!-- Cancel Order Button -->

										<c:if test="${order.status == 'PLACED'}">

											<form action="${pageContext.request.contextPath}/cancel-order" method="post"
												onsubmit="return confirm('Are you sure you want to cancel this order?');">

												<input type="hidden" name="orderId" value="${order.id}">

												<button type="submit" class="btn btn-full"
													style="background-color:#cc0c39; color:white;">

													Cancel Order

												</button>

											</form>

										</c:if>

										<!-- Cancelled Order Message -->

										<c:if test="${order.status == 'CANCELLED'}">

											<div class="error-message">

												This order has been cancelled.

											</div>

											<p style="color:green; text-align:center;">

												No payment is required.

											</p>

										</c:if>

									</div>

									<br><br>

								</c:forEach>

							</c:when>

							<c:otherwise>

								<div class="empty-message">

									<h2>No Orders Yet</h2>

									<p>
										Your purchased products will appear here.
									</p>

									<br>

									<a href="${pageContext.request.contextPath}/products" class="btn">

										Start Shopping

									</a>

								</div>

							</c:otherwise>

						</c:choose>

						<div class="profile-actions">

							<a href="${pageContext.request.contextPath}/products" class="btn">

								Continue Shopping

							</a>

						</div>

					</main>

					<footer class="footer">

						<h2>Shop Zen</h2>

						<p>&copy; 2026 Shop Zen. All Rights Reserved.</p>

					</footer>

			</body>

			</html>