<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>Update Batch</title>
</head>
<body>
<h2>Update Batch</h2>

<form action="${pageContext.request.contextPath}/BatchController" method="post">
  <input type="hidden" name="action" value="update">
  <input type="hidden" name="bid" value="${b.bid}">
  Name: <input type="text" name="name" value="${b.name}"><br><br>
  Start Time: <input type="text" name="startTime" value="${b.startTime}"><br><br>
  End Time: <input type="text" name="endTime" value="${b.endTime}"><br><br>
  Capacity: <input type="number" name="capacity" value="${b.capacity}"><br><br>
  <input type="submit" value="Save">
</form>
<p><a href="${pageContext.request.contextPath}/BatchController">Back to list</a></p>

</body>
</html>
