<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Update User</title>
</head>
<body>
<h2>Update User</h2>

<c:forEach var="user" items="${users}">
    <form action="updateUser" method="post">
        <input type="hidden" name="userId" value="${user.userId}"/>

        <p>
            <label>Username:</label>
            <input type="text" name="username" value="${user.username}" required/>
        </p>

        <p>
            <label>Full Name:</label>
            <input type="text" name="fullName" value="${user.fullName}" required/>
        </p>

        <p>
            <label>Email:</label>
            <input type="email" name="email" value="${user.email}" required/>
        </p>

        <p>
            <button type="submit">Update</button>
        </p>
    </form>
    <hr/>
</c:forEach>

</body>
</html>
