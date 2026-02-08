
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>

<%@ include file="headerexercise.jsp" %>

<hr>


<jsp:include page="messageexercise.jsp" />

<hr>


<%
    RequestDispatcher rd = request.getRequestDispatcher("time");
    rd.include(request, response);
%>
</body>
</html>
