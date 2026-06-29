<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>School Management</title>
    <style>
        div{
           text-align: center;
            box-shadow: 0 4px 8px 0 rgba(0,0,0,0.2);
            border-radius:18px;
            width: 450px;
            margin-left: auto;
            margin-right: auto;
            padding:50px;
        }

        input[type=text], input[type=password] {

            width:auto;
            display:inline;
            border:1px solid #7a7373;
            border-radius:6px;
            box-sizing:border-box;
            margin-top:8px;
            padding:8px;


        }
        input[type=submit] {
            width:auto;
            background-color: cornflowerblue;
            color: cornsilk;
            padding: 8px;
            margin: 8px;
            border: none;
            border-radius: 6px;
            cursor: pointer;
        }
    </style>
</head>
<body>
    <div>

        <h3>Hello, Admin</h3>
        <form action="login" method="post">
            <b>Username:</b><input type="text" name="textUsername" required><br>
            <b>Password:</b><input type="password" name="textPassword"  required><br>
            <input type="submit" value="LOGIN"><br>
        </form>
    </div>

</body>

</html>