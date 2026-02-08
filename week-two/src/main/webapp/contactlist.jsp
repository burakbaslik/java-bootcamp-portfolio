<%@ page import="java.util.List" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    String username = (String) session.getAttribute("username");
    List<String> contactList = (List<String>) session.getAttribute("contactList");
%>
<html>
<head>
    <title>Title</title>
</head>
<body>
    <h1>Selamlar, <%= username %>!</h1>
    <p>Senin kişi listen:</p>
    <ul>
        <% for(String contact : contactList) { %>
        <li><%= contact %></li>
        <% } %>
    </ul>
</body>
</html>
