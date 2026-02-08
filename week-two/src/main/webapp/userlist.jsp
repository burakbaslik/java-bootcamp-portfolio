<%--
  Created by IntelliJ IDEA.
  User: burak
  Date: 30.07.2025
  Time: 11:25
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Title</title>
</head>
<body>

    <c:forEach items="${users}" var="u">
        ${u.getName} ${u.getSurname} <br/>
    </c:forEach>

</body>
</html>
