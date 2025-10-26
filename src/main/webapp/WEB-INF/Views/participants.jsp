<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html><head><title>Participants</title></head>
<body>
<h2>Participants</h2>
<table border="1" cellpadding="6">
  <tr><th>ID</th><th>Name</th><th>Phone</th><th>Email</th><th>Batch</th><th>Actions</th></tr>
  <c:forEach var="p" items="${participants}">
    <tr>
      <td>${p.pid}</td>
      <td>${p.name}</td>
      <td>${p.phone}</td>
      <td>${p.email}</td>
      <td><c:out value="${p.bid}"/></td>
      <td>
        <a href="${pageContext.request.contextPath}/ParticipantController?action=edit&pid=${p.pid}">Edit</a> |
		<a href="${pageContext.request.contextPath}/ParticipantController?action=delete&pid=${p.pid}"
   			onclick="return confirm('Delete?')">Delete</a>
      </td>
    </tr>
  </c:forEach>
</table>
<p>
  <a href="${pageContext.request.contextPath}/add-participant.html">Add another</a> |
  <a href="${pageContext.request.contextPath}/index.jsp">Home</a>
</p>

</body></html>
