<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
  <title>Message</title>
  <meta charset="utf-8">
  <style>
    body { font-family: sans-serif; margin: 2rem; }
    .card { border: 1px solid #ccc; padding: 1rem; max-width: 520px; }
  </style>
</head>
<body>
  <div class="card">
    <h3>${msg}</h3>
    <p>
      <a href="${pageContext.request.contextPath}/index.jsp">Home</a> ·
      <a href="${pageContext.request.contextPath}/ParticipantController">Participants</a> ·
      <a href="${pageContext.request.contextPath}/BatchController">Batches</a>
    </p>
  </div>
</body>
</html>
