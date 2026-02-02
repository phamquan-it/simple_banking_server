<%@ page import="entities.Users"%>
<%
    String error = (String) request.getAttribute("error");
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>BankPress Login</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-50 flex items-center justify-center h-screen">

<div class="bg-white p-10 rounded-xl shadow-md w-full max-w-sm">
    <h1 class="text-2xl font-bold mb-6 text-center text-blue-600">BankPress Login</h1>

    <% if(error != null) { %>
        <div class="text-red-600 mb-4 text-center"><%= error %></div>
    <% } %>

    <form method="post" action="login" class="space-y-4">
        <div>
            <label class="block mb-1">Email</label>
            <input type="email" name="email" class="w-full p-2 border rounded" required>
        </div>
        <div>
            <button type="submit" class="w-full bg-blue-600 text-white p-2 rounded hover:bg-blue-700 transition">Login</button>
        </div>
    </form>
</div>

</body>
</html>
