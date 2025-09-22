<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Список книг</title>
</head>
<body>

<h2>Список книг</h2>

<ul>
    <c:forEach var="book" items="${books}">
        <li>
            ${book.author}:${book.title}
        </li>
    </c:forEach>

</ul>

</body>
</html>
