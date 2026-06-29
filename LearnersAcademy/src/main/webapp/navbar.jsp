<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>

<head>
<title>Nvabar</title>
<link rel="icon" type="image/x-icon" href="images/logo.png">
<link
	href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css"
	rel="stylesheet">
</head>

<body>
	<nav class="navbar navbar-expand-lg" style="background-color: #e3f2fd">
		<div class="container-fluid">
			<a class="navbar-brand" href="home.jsp"> <img
				src="images/logo.png" alt="Logo"
				width="40" height="40" class="d-inline-block align-text-top">
				LearnersAcademy
			</a>
			<button class="navbar-toggler" type="button"
				data-bs-toggle="collapse" data-bs-target="#navbarNavDropdown"
				aria-controls="navbarNavDropdown" aria-expanded="false"
				aria-label="Toggle navigation">
				<span class="navbar-toggler-icon"></span>
			</button>

			<div class="collapse navbar-collapse" id="navbarNavDropdown">
				<ul class="navbar-nav ms-auto">
					<li class="nav-item dropdown"><a
						class="nav-link dropdown-toggle" href="#" role="button"
						data-bs-toggle="dropdown" aria-expanded="false">
							Administration </a>
						<ul class="dropdown-menu">
							<li><a class="dropdown-item" href="add.jsp">Add</a></li>
							<li><a class="dropdown-item"
								href="/LearnersAcademy/AssignServlet">Assign</a></li>
							<li><a class="dropdown-item"
								href="/LearnersAcademy/ViewServlet">View</a></li>
						</ul></li>
					<%
					String admin = (String) session.getAttribute("admin");

					if (admin == null) {
					%>
					<li class="nav-item"><a class="nav-link" href="login.jsp">Login</a></li>
					<%
					} else {
					%>
					<li class="nav-item"><a class="nav-link"
						href="/LearnersAcademy/LogoutServlet">Logout</a></li>
					<%
					}
					%>

				</ul>
			</div>
		</div>
	</nav>
	<script
		src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>