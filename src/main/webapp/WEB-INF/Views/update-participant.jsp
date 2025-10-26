<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>

<form action="${pageContext.request.contextPath}/ParticipantController" method="post">
  <input type="hidden" name="action" value="update">
  <input type="hidden" name="pid" value="${p.pid}">
	  Name: <input type="text" name="name" value="${p.name}"><br><br>
	  Phone: <input type="text" name="phone" value="${p.phone}"><br><br>
	  Email: <input type="text" name="email" value="${p.email}"><br><br>
	  Batch ID: <input type="text" name="bid" value="${p.bid}"><br><br>
  <input type="submit" value="Save">
</form>
<p><a href="${pageContext.request.contextPath}/ParticipantController">Back to list</a></p>

</body>
</html>