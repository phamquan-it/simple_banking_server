<%-- 
    Document   : testUser
    Created on : Oct 6, 2025, 9:30:53 AM
    Author     : phamquan
--%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Test validation</title>
    </head>
    <body>
        <h2>User Validation Form</h2>
        <form action="<c:url value='/UsersServlet' />" method="post">
            <label for="username">Username:</label>
            <input type="text" id="username" name="username"><br><br>

            <label for="email">Email:</label>
            <input type="text" idemail" name="email"><br><br>

            <button type="submit">Validate</button>
        </form>
    </body>
</html>
