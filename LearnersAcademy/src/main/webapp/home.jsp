<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
     <%@ include file="navbar.jsp" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Home</title>
<style>
.hero-image{
background-image:linear-gradient(rgba(0,0,0,0.5), rgba(0,0,0,0.5)),
 url("/LearnersAcademy/images/logo.png");
height:740px;
width:100%;
background-position:center;
background-repeat:no-repeat;
background-size:cover;
position:relative;

}

.hero-text{
text-align: center;
position: absolute;
top:50%;
left:50%;
transform:translate(-50%,-50%);
color:white;

}

</style>
</head>
<body>
<div class="hero-image">
<div class="hero-text">
<h3>Welcome to LearnersAcademy</h3>
<p>Administration made easier.</p>
</div></div>
</body>
</html>