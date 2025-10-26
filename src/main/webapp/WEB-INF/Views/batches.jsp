<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
  <title>Batches</title>
</head>
<body>
<h2>Batches</h2>

<c:choose>
  <c:when test="${empty batches}">
    <p>No batches found.</p>
  </c:when>
  <c:otherwise>
    <table border="1" cellpadding="6">
      <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Start</th>
        <th>End</th>
        <th>Capacity</th>
        <th>Actions</th>
      </tr>
      <c:forEach var="b" items="${batches}">
        <tr>
          <td>${b.bid}</td>
          <td>${b.name}</td>
          <td>${b.startTime}</td>
          <td>${b.endTime}</td>
          <td>${b.capacity}</td>
          <td>
            <a href="${pageContext.request.contextPath}/BatchController?action=edit&bid=${b.bid}">Edit</a> |
			<a href="${pageContext.request.contextPath}/BatchController?action=delete&bid=${b.bid}"
			   onclick="return confirm('Delete?')">Delete</a>
          </td>
        </tr>
      </c:forEach>
    </table>
  </c:otherwise>
</c:choose>

<p>
  <a href="${pageContext.request.contextPath}/add-batch.html">Add new batch</a> |
  <a href="${pageContext.request.contextPath}/index.jsp">Home</a>
</p>

</body>
</html>
