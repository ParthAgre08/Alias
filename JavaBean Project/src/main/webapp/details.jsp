<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Details</title>
</head>
<body>
<h2>Student Detail</h2>
<jsp:useBean id="s" class="beans.Student" scope="request"/>

<jsp:setProperty name="s" property="*" />

<h4>Name :- <jsp:getProperty name="s" property="name" /></h4>
<h4>Age :- <jsp:getProperty name ="s" property="age" /></h4>
<h4>Branch :- <jsp:getProperty name="s" property="branch" /></h4>
</body>
</html>