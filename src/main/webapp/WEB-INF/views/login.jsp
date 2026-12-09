<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>login</title>
</head>
<body>

<h1>Login</h1>
<p style = "color:red">${error}</p>

<form method='POST' action= "${pageContext.request.contextPath}/login">
Username:
<input type="text" name="username"><br>
Password:
<input type="password" name="password"><br>
<button type="submit">Log in</button>
</form>

</body>
</html>