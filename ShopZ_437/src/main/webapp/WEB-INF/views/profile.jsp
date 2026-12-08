<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

	<%@ taglib prefix="c" uri="jakarta.tags.core" %>

		<!DOCTYPE html>
		<html>

		<head>

			<meta charset="UTF-8">

			<meta name="viewport" content="width=device-width, initial-scale=1.0">

			<title>My Profile | Shop Zen</title>

			<link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">

			<link rel="icon" href="${pageContext.request.contextPath}/images/logo.png">

		</head>

		<body>

			<%@ include file="shop-nav.jspf" %>

				<main class="container">

					<h1 class="section-title">My Profile</h1>

					<p class="section-description">
						View and manage your account information.
					</p>

					<!-- Success Message -->

					<c:if test="${not empty success}">

						<div class="success-message">

							<c:out value="${success}" />

						</div>

					</c:if>

					<!-- Error Message -->

					<c:if test="${not empty error}">

						<div class="error-message">

							<c:out value="${error}" />

						</div>

					</c:if>

					<div class="profile-card">

						<!-- Profile Header -->

						<div class="profile-header">

							<div class="avatar">

								👤

							</div>

							<h2>

								<c:out value="${sessionScope.loggedUser.name}" />

							</h2>

							<p>Shop Zen Customer</p>

						</div>

						<!-- View Profile Section -->

						<div id="viewProfile">

							<div class="profile-row">

								<span class="profile-label">
									Customer ID
								</span>

								<span class="profile-value">

									${sessionScope.loggedUser.id}

								</span>

							</div>

							<div class="profile-row">

								<span class="profile-label">
									Full Name
								</span>

								<span class="profile-value">

									<c:out value="${sessionScope.loggedUser.name}" />

								</span>

							</div>

							<div class="profile-row">

								<span class="profile-label">
									Email Address
								</span>

								<span class="profile-value">

									<c:out value="${sessionScope.loggedUser.email}" />

								</span>

							</div>

							<div class="profile-row">

								<span class="profile-label">
									Mobile Number
								</span>

								<span class="profile-value">

									<c:out value="${sessionScope.loggedUser.mobile}" />

								</span>

							</div>

							<div class="profile-row">

								<span class="profile-label">
									Username
								</span>

								<span class="profile-value">

									<c:out value="${sessionScope.loggedUser.username}" />

								</span>

							</div>

							<div class="profile-actions">

								<button type="button" class="btn btn-orange" onclick="showEditProfile()">

									Edit Profile

								</button>

								<a href="${pageContext.request.contextPath}/products" class="btn">

									Continue Shopping

								</a>

							</div>

							<div class="profile-actions">

								<a href="${pageContext.request.contextPath}/orders" class="btn">

									My Orders

								</a>

								<a href="${pageContext.request.contextPath}/cart" class="btn">

									My Cart

								</a>

							</div>

						</div>

						<!-- Edit Profile Section -->

						<div id="editProfile" style="display:none;">

							<h2>Edit Profile</h2>

							<br>

							<form action="${pageContext.request.contextPath}/update-profile" method="post">

								<!-- Full Name -->

								<div class="form-group">

									<label>Full Name</label>

									<input type="text" name="name"
										value="<c:out value='${sessionScope.loggedUser.name}'/>" maxlength="255"
										required>

								</div>

								<!-- Email -->

								<div class="form-group">

									<label>Email Address</label>

									<input type="email" name="email"
										value="<c:out value='${sessionScope.loggedUser.email}'/>" maxlength="255"
										required>

								</div>

								<!-- Mobile Number -->

								<div class="form-group">

									<label>Mobile Number</label>

									<input type="tel" name="mobile"
										value="<c:out value='${sessionScope.loggedUser.mobile}'/>" pattern="[0-9]{10}"
										maxlength="10" required>

								</div>

								<!-- Username -->

								<div class="form-group">

									<label>Username</label>

									<input type="text" name="username"
										value="<c:out value='${sessionScope.loggedUser.username}'/>" maxlength="255"
										required>

								</div>

								<!-- Buttons -->

								<button type="submit" class="btn btn-full">

									Save Changes

								</button>

								<br><br>

								<button type="button" class="btn btn-orange btn-full" onclick="hideEditProfile()">

									Cancel

								</button>

							</form>

						</div>

						<br>

						<!-- Logout -->

						<form action="${pageContext.request.contextPath}/logout" method="post">

							<button type="submit" class="btn btn-full" style="background-color:#cc0c39; color:white;">

								Logout

							</button>

						</form>

					</div>

				</main>

				<footer class="footer">

					<h2>Shop Zen</h2>

					<p>&copy; 2026 Shop zen. All Rights Reserved.</p>

				</footer>

				<!-- JavaScript -->

				<script>

					function showEditProfile() {

						document.getElementById("viewProfile").style.display = "none";

						document.getElementById("editProfile").style.display = "block";
					}

					function hideEditProfile() {

						document.getElementById("viewProfile").style.display = "block";

						document.getElementById("editProfile").style.display = "none";
					}

				</script>

				<c:if test="${not empty error}">

					<script>

						showEditProfile();

					</script>

				</c:if>

		</body>

		</html>