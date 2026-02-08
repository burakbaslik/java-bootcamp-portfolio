<%@ page import="java.util.Random" %><%--
  Created by IntelliJ IDEA.
  User: burak
  Date: 29.07.2025
  Time: 16:20
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<h2>Welcome!</h2>

<% String name = "Buraksasassaas"; int age = 24; %>
<p style="background-color: blanchedalmond; border-radius: 10px; width: 200px; height: 200px">
    Name: <strong><%= name%></strong>
</p>
<p>
    Age: <strong><%= age %></strong>
</p>

<h3>5 sayı</h3>
<ul>
    <%
        Random rand = new Random();
        for (int i = 0; i < 5; i++) {
            int randomNum = rand.nextInt(100);
    %>
    <li><%= randomNum %></li>
    <%
        }
    %>
</ul>
</body>
</html>
