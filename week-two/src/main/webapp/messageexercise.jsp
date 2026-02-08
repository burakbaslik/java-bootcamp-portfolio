<%@ page import="java.util.Calendar" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<%
    String[] days = { "Sunday", "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday" };
    Calendar cal = Calendar.getInstance();
    String today = days[cal.get(Calendar.DAY_OF_WEEK) - 1];
%>
<p>Hello, today is <strong><%= today %></strong>!</p>

</body>
</html>
