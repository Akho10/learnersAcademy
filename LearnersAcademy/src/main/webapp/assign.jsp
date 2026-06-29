<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="java.util.List" %>
    <%@ page import="com.model.Teacher" %>
    <%@ page import="com.model.Subject" %>
    <%@ page import="com.model.Classroom" %>
    
     <%@ include file="navbar.jsp" %>
     
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Assign</title>
</head>
<body>

<h2>Assign Teacher</h2>

<form action="TeacherAssignmentServlet" method="post">

<label>Teacher:</label>
<select name="teacherId">
<%
    List<Teacher> teachers = (List<Teacher>) request.getAttribute("teachers");
    for (Teacher t : teachers) {
%>
    <option value="<%= t.getId() %>">
        <%= t.getFirstName() %> <%= t.getLastName() %>
    </option>
<%
    }
%>
</select>

<br><br>

<label>Subject:</label>
<select name="subjectId">
<%
    List<Subject> subjects = (List<Subject>) request.getAttribute("subjects");
    for (Subject s : subjects) {
%>
    <option value="<%= s.getId() %>">
        <%= s.getName() %>
    </option>
<%
    }
%>
</select>

<br><br>

<label>Classroom:</label>
<select name="classroomId">
<%
    List<Classroom> classes = (List<Classroom>) request.getAttribute("classrooms");
    for (Classroom c : classes) {
%>
    <option value="<%= c.getId() %>">
        <%= c.getName() %>
    </option>
<%
    }
%>
</select>

<br><br>

<button type="submit">Assign</button> 


</form>
<br><br>

<a href="home.jsp">Back to Home</a>   <a href="/LearnersAcademy/ViewServlet">Next to View</a><br>

</body>
</html>