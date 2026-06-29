<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ page import="java.util.List"%>
<%@ page import="com.model.Student"%>
<%@ page import="com.model.Classroom"%>
<%@ page import="com.model.Teacher"%>
<%@ page import="com.model.Subject"%>
<%@ page import="com.model.TeacherAssignment"%>


 <%@ include file="navbar.jsp" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View</title>
<style>
h3{
text-align: center;
}
table{
border-collpase:collapse;
margin-left:auto;
margin-right:auto;
width:80%;
}
tr{
border-bottom: 1px solid #ddd;
}
tr:hover{background-color:#D6EEEE;}
</style>
</head>
<body>
<br><br>
	<h3>View Students</h3>
	<table class="table-primary">
		<%
		List<Student> students = (List<Student>) request.getAttribute("students");

		if (students != null && !students.isEmpty()) {
			for (Student stu : students) {
		%>

		<tr>
			<th>ID</th>
			<th>First Name</th>
			<th>Last Name</th>
			<th>Class</th>

		</tr>
		<tr>
			<td><%=stu.getId()%></td>
			<td><%=stu.getFirstName()%></td>
			<td><%=stu.getLastName()%></td>
			<td><%=stu.getClassroom().getName()%></td>

			<%
			}
			} else {
			%>

			<td>No students found. <a href="add.jsp">Add student</a></td>
		</tr>
		<%
		}
		%>


	</table>

	<br>
	<br>

	<h3>View Classrooms</h3>
	<table>
		<%
		List<Classroom> classrooms = (List<Classroom>) request.getAttribute("classrooms");

		if (classrooms != null && !classrooms.isEmpty()) {
			for (Classroom cl : classrooms) {
		%>
		<tr>
			<th>ID</th>
			<th>Name</th>


		</tr>
		<tr>
			<td><%=cl.getId()%></td>
			<td><%=cl.getName()%></td>

			<%
			}
			} else {
			%>

			<td>No classroooms found. <a href="add.jsp">Add classroom</a></td>
		</tr>
		<%
		}
		%>

	</table>


	<br>
	<br>

	<h3>View Teachers</h3>
	<table>
		<%
		List<Teacher> teachers = (List<Teacher>) request.getAttribute("teachers");

		if (teachers != null && !teachers.isEmpty()) {
			for (Teacher t : teachers) {
		%>
		<tr>
			<th>ID</th>
			<th>Title</th>
			<th>First Name</th>
			<th>Last Name</th>


		</tr>
		<tr>
			<td><%=t.getId()%></td>
			<td><%=t.getTitle()%></td>
			<td><%=t.getFirstName()%></td>
			<td><%=t.getLastName()%></td>

			<%
			}
			} else {
			%>

			<td>No teachers found. <a href="add.jsp">Add teacher</a></td>
		</tr>
		<%
		}
		%>

	</table>

	<br>
	<br>

	<h3>View Subjects</h3>
	<table>
		<%
		List<Subject> subjects = (List<Subject>) request.getAttribute("subjects");

		if (subjects != null && !subjects.isEmpty()) {
			for (Subject subj : subjects) {
		%>
		<tr>
			<th>ID</th>
			<th>Name</th>
			<th>Class</th>


		</tr>
		<tr>
			<td><%=subj.getId()%></td>
			<td><%=subj.getName()%></td>
			<!-- printing  a list of classrooms -->
			<td>
				<%
				for (Classroom c : subj.getClassrooms()) {
				%> <%=c.getName()%> <%
 }
 %>
			</td>

			<%
			}
			} else {
			%>

			<td>No subjects found. <a href="add.jsp">Add subject</a></td>
		</tr>
		<%
		}
		%>

	</table>

	<br>
	<br>

	<h3>View Assignments</h3>
	<table>
		<tr>
			<th>ID</th>
			<th>Teacher</th>
			<th>Classroom</th>
			<th>Subject</th>



		</tr>
		<%
		List<TeacherAssignment> tassignments = (List<TeacherAssignment>) request.getAttribute("assignments");

		if (tassignments != null && !tassignments.isEmpty()) {
			for (TeacherAssignment ta : tassignments) {
		%>

		<tr>
			<td><%=ta.getAssignment_id()%></td>
			<td><%=ta.getTeacher().getFirstName()%> <%=ta.getTeacher().getLastName()%></td>
			<td><%=ta.getClassroom().getName()%></td>
			<td><%=ta.getSubject().getName()%></td>

			<%
			}
			} else {
			%>

			<td>No assignments found. <a href="assign.jsp">Add assignment</a></td>
		</tr>
		<%
		}
		%>

	</table>
	<br>
	
	<a href="add.jsp">Back to Add</a> <a href="home.jsp">Exit</a>
	

</body>
</html>