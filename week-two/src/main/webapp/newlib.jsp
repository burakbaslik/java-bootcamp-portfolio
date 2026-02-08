<%@ page import="java.util.List" %>
<%@ page import="com.example.obssweektwo.PartThree.DependencyAppend.Person" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="test" uri="jakarta.tags.core" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<%
    List<Person> people = (List<Person>) request.getAttribute("people");
    if (people != null) {
        for (Person p : people) {
%>
<p><%= p.getFirstName() %></p>
<p><%= p.getLastName() %></p>
<%
    }
} else {
%>
<p>Kişi listesi bulunamadı.</p>
<%
    }
%>
</body>
</html>
