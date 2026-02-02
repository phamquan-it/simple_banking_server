<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
    <head>
        <title>Users List</title>
        <!-- TailwindCSS CDN -->
        <script src="https://cdn.tailwindcss.com"></script>
    </head>
    <body class="bg-gray-100 p-8">

        <div class="max-w-6xl mx-auto bg-white p-6 rounded shadow">
            <div class="mb-4">
                <a href="<c:url value='/' />" class="text-blue-600 hover:underline">Home</a>
            </div>

            <h2 class="text-2xl font-bold mb-6">Users List (Page ${page.pageIndex} / ${page.totalPages})</h2>

            <div class="overflow-x-auto">
                <table class="min-w-full border border-gray-200 rounded">
                    <thead class="bg-gray-200">
                        <tr>
                            <th class="px-4 py-2 border">ID</th>
                            <th class="px-4 py-2 border">Username</th>
                            <th class="px-4 py-2 border">Full Name</th>
                            <th class="px-4 py-2 border">Email</th>
                            <th class="px-4 py-2 border">Enabled</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="user" items="${page.data}">
                            <tr class="hover:bg-gray-50 cursor-pointer">
                                <td class="px-4 py-2 border">${user.userId}</td>
                                <td class="px-4 py-2 border">
                                    <a href="<c:url value='/AccountServlet'><c:param name='user_id' value='${user.userId}'/></c:url>" 
                                       class="text-blue-600 hover:underline">
                                        ${user.username}
                                    </a>
                                </td>
                                <td class="px-4 py-2 border">${user.fullName}</td>
                                <td class="px-4 py-2 border">${user.email}</td>
                                <td class="px-4 py-2 border">${user.enabled}</td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </div>

            <!-- Pagination -->
            <div class="mt-4 flex space-x-2">
                <c:forEach begin="1" end="${page.totalPages}" var="i">
                    <c:choose>
                        <c:when test="${i == page.pageIndex}">
                            <span class="px-3 py-1 bg-blue-600 text-white rounded">${i}</span>
                        </c:when>
                        <c:otherwise>
                            <a href="?page=${i}" class="px-3 py-1 border border-gray-300 rounded hover:bg-gray-200">${i}</a>
                        </c:otherwise>
                    </c:choose>
                </c:forEach>
            </div>
        </div>

    </body>
</html>
