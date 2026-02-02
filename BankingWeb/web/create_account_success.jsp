<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Account Created</title>
    <!-- Tailwind CSS CDN -->
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-blue-50 flex items-center justify-center min-h-screen">

<div class="bg-white p-8 rounded shadow-md w-full max-w-md text-center">
    <h1 class="text-3xl font-bold text-blue-600 mb-4">✅ Account Created Successfully!</h1>

    <c:if test="${not empty account}">
        <p class="text-gray-700 mb-2">Account Number: <span class="font-mono font-semibold">${account.accountNumber}</span></p>
        <p class="text-gray-700 mb-2">Account Type: ${account.accountType}</p>
        <p class="text-gray-700 mb-2">Balance: ${account.balance} ${account.currency}</p>
        <p class="text-gray-700 mb-4">Created At: <fmt:formatDate value="${account.createdAt}" pattern="yyyy-MM-dd HH:mm:ss"/></p>
    </c:if>

    <div class="space-x-4">
        <a href="<c:url value='/UsersServlet' />" 
           class="inline-block bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700">Back to My Accounts</a>
        <a href="<c:url value='/' />" 
           class="inline-block bg-gray-300 text-gray-800 px-4 py-2 rounded hover:bg-gray-400">Home</a>
    </div>
</div>

</body>
</html>
