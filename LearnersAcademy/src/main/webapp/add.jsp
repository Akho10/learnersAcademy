<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ include file="navbar.jsp"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add</title>
<style>
div {
	text-align: center;
	box-shadow: 0 4px 8px 0 rgba(0, 0, 0, 0.2);
	border-radius: 18px;
	width: 450px;
	margin-left: auto;
	margin-right: auto;
	padding: 12px;
}
</style>
</head>
<body>
	<div>
		<form action="StudentServlet" method="post">
			<br>

			<h3>Add Student</h3>
			<br> First name:<input type="text" name="fname"><br>
			Last name:<input type="text" name="lname"><br> Class
			name:<input type="text" name="className" placeholder="eg.Grade 1"><br>

			<input type="submit" name="Add Student" value="Add Student"><br>
			<br> <a href="/LearnersAcademy/ViewServlet">List students</a><br>
			<br>


		</form>
	</div>
	<br>
	<br>

	<div>
		<form action="ClassroomServlet" method="post">
			<br>

			<h3>Add Classroom</h3>
			<br> Class name:<input type="text" name="classroom_name"
				placeholder="eg.Grade 1"><br> <input type="submit"
				name="Add Classroom" value="Add Classroom"><br>
			<br> <a href="/LearnersAcademy/ViewServlet">List classrooms</a><br>
			<br>

		</form>
	</div>
	<br>
	<br>

	<div>
		<form action="TeacherServlet" method="post">
			<br>

			<h3>Add Teacher</h3>
			<br> Title:<input type="text" name="title"
				placeholder="Mr/Miss/Ms/Mrs"><br> First name:<input
				type="text" name="tFname"><br> Last name:<input
				type="text" name="tLname"><br> <input type="submit"
				name="Add Teacher" value="Add Teacher"><br>
			<br> <a href="/LearnersAcademy/ViewServlet">List teachers</a><br>
			<br>

		</form>
	</div>
	<br>
	<br>

	<div>
		<form action="SubjectServlet" method="post">
			<br>

			<h3>Add Subject</h3>
			<br> Name:<input type="text" name="subject_name"><br>
			Class:<input type="text" name="class_name" placeholder="eg.Grade 1"><br>

			<input type="submit" name="Add Subject" value="Add Subject"><br>
			<br> <a href="/LearnersAcademy/ViewServlet">List subjects</a><br>
			<br>

		</form>
	</div>

	<a href="home.jsp">Back to Home</a>
	<a href="/LearnersAcademy/ViewServlet">Next to View</a>
	<br>
</body>
</html>