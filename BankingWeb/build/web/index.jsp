<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Banking Web</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100 min-h-screen flex flex-col">

    <!-- Header / Navbar -->
    <header class="bg-white shadow">
        <div class="max-w-6xl mx-auto px-4 py-4 flex justify-between items-center">
            <h1 class="text-2xl font-bold text-blue-600">Banking Web</h1>
            <nav class="space-x-4">
                <c:choose>
                    <c:when test="${not empty pageContext.request.userPrincipal}">
                        <span class="text-gray-700">Hello, <%= request.getUserPrincipal().getName() %></span>
                        <c:if test="${request.isUserInRole('admin')}">
                            <span class="text-sm text-green-600 font-medium">[Admin]</span>
                        </c:if>
                        <c:if test="${request.isUserInRole('user')}">
                            <span class="text-sm text-yellow-600 font-medium">[User]</span>
                        </c:if>
                        <a href="${pageContext.request.contextPath}/Logout" 
                           class="px-3 py-1 bg-red-500 text-white rounded hover:bg-red-600">Logout</a>
                    </c:when>
                    <c:otherwise>
                        <a href="<c:url value='/login.jsp' />" 
                           class="px-3 py-1 bg-blue-500 text-white rounded hover:bg-blue-600">Login</a>
                        <a href="<c:url value='/register.jsp' />" 
                           class="px-3 py-1 bg-green-500 text-white rounded hover:bg-green-600">Register</a>
                    </c:otherwise>
                </c:choose>
            </nav>
        </div>
    </header>

    <!-- Hero Section -->
    <section class="flex-grow flex items-center justify-center bg-gradient-to-r from-blue-100 to-blue-200">
        <div class="text-center px-4">
            <h2 class="text-4xl md:text-5xl font-bold text-blue-700 mb-4">Welcome to Banking Web</h2>
            <p class="text-gray-700 mb-6">Manage your accounts, track transactions, and explore banking services safely and efficiently.</p>
            <div class="space-x-4">
                <a href="<c:url value='/UsersServlet' />" 
                   class="px-6 py-3 bg-blue-600 text-white rounded-lg shadow hover:bg-blue-700">View Users</a>
                <a href="<c:url value='/AccountsServlet' />" 
                   class="px-6 py-3 bg-green-600 text-white rounded-lg shadow hover:bg-green-700">View Accounts</a>
            </div>
        </div>
    </section>

    <!-- Footer -->
    <footer class="bg-white shadow mt-6">
        <div class="max-w-6xl mx-auto px-4 py-4 text-center text-gray-600">
            &copy; 2025 Banking Web. All rights reserved.
        </div>
    </footer>

</body>
</html>
