<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Create New Account</title>
    <!-- Tailwind CDN -->
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100 p-8">

<div class="max-w-md mx-auto bg-white p-6 rounded shadow">

    <!-- Back Button -->
    <div class="mb-4">
        <a href="<c:url value='/UsersServlet' />" 
           class="inline-block px-4 py-2 bg-gray-500 text-white rounded hover:bg-gray-600">
            &larr; Back to Users List
        </a>
    </div>

    <h2 class="text-2xl font-bold mb-6">Create New Bank Account</h2>

    <form action="<c:url value='/CreateAccountServlet' />" method="post" class="space-y-4">
        <div>
            <label for="initialDeposit" class="block font-medium mb-1">Initial Deposit</label>
            <input type="number" step="0.01" name="initialDeposit" id="initialDeposit" required
                   class="w-full border border-gray-300 rounded px-3 py-2 focus:outline-none focus:ring-2 focus:ring-blue-500"/>
        </div>

        <div class="flex space-x-2">
            <button type="submit" class="bg-green-600 text-white px-4 py-2 rounded hover:bg-green-700 shadow">
                Create Account
            </button>
            <button type="reset" class="bg-gray-300 text-gray-700 px-4 py-2 rounded hover:bg-gray-400">
                Reset
            </button>
        </div>
    </form>

    <c:if test="${not empty param.msg}">
        <p class="mt-4 text-green-600 font-medium">${param.msg}</p>
    </c:if>
</div>

</body>
</html>
