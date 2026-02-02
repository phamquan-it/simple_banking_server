<%@ page import="entities.Users"%>
<%@ page import="java.util.Set" %>
<%@ page import="javax.validation.ConstraintViolation" %>

<%
    Set<ConstraintViolation<Users>> errors = 
        (Set<ConstraintViolation<Users>>) request.getAttribute("errors");
    Users user = (Users) request.getAttribute("user");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Register User</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-50 font-sans p-10">
    <div class="max-w-md mx-auto bg-white p-8 rounded-xl shadow">
        <h1 class="text-2xl font-bold mb-6">Register User</h1>

        <% if(errors != null) { %>
            <div class="mb-4 text-red-600">
                <ul>
                <% for(ConstraintViolation<Users> err : errors) { %>
                    <li><%= err.getPropertyPath() %>: <%= err.getMessage() %></li>
                <% } %>
                </ul>
            </div>
        <% } %>

        <form method="post" action="/BankingWeb/User" class="space-y-4">
            <div>
                <label class="block mb-1">Email</label>
                <input type="email" name="email" class="w-full p-2 border rounded" value="<%= user != null ? user.getEmail() : "" %>">
            </div>
            <div>
                <label class="block mb-1">Full Name</label>
                <input type="text" name="fullName" class="w-full p-2 border rounded" value="<%= user != null ? user.getFullName() : "" %>">
            </div>
            <div>
                <button type="submit" class="w-full bg-blue-600 text-white p-2 rounded hover:bg-blue-700 transition">Register</button>
            </div>
        </form>
    </div>
</body>
</html>
