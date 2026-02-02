<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>

<html>
    <head>
        <title>User Accounts</title>
        <!-- Tailwind CDN -->
        <script src="https://cdn.tailwindcss.com"></script>
    </head>
    <body class="bg-gray-100 p-8">

        <div class="max-w-4xl mx-auto bg-white p-6 rounded shadow">
            <!-- Back Button -->
            <div class="mb-4">
                <a href="javascript:history.back()" 
                   class="inline-block px-4 py-2 bg-gray-500 text-white rounded hover:bg-gray-600">
                    &larr; Back
                </a>
            </div>
            <h2 class="text-2xl font-bold mb-6">User Information</h2>

            <form action="UpdateUserServlet" method="post" class="space-y-4">
                <input type="hidden" name="userId" value="${user.userId}" />

                <div>
                    <label for="username" class="block font-medium mb-1">Username</label>
                    <input type="text" id="username" name="username" value="${user.username}" readonly
                           class="w-full border border-gray-300 rounded px-3 py-2 bg-gray-100"/>
                </div>

                <div>
                    <label for="fullName" class="block font-medium mb-1">Full Name</label>
                    <input type="text" id="fullName" name="fullName" value="${user.fullName}"
                           class="w-full border border-gray-300 rounded px-3 py-2"/>
                </div>

                <div>
                    <label for="email" class="block font-medium mb-1">Email</label>
                    <input type="email" id="email" name="email" value="${user.email}"
                           class="w-full border border-gray-300 rounded px-3 py-2"/>
                </div>

                <div>
                    <label for="enabled" class="block font-medium mb-1">Enabled</label>
                    <select id="enabled" name="enabled" class="w-full border border-gray-300 rounded px-3 py-2">
                        <option value="true" <c:if test="${user.enabled}">selected</c:if>>Yes</option>
                        <option value="false" <c:if test="${not user.enabled}">selected</c:if>>No</option>
                        </select>
                    </div>

                    <div class="flex space-x-2">
                        <button type="submit" class="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700">Update</button>
                        <button type="reset" class="bg-gray-300 text-gray-700 px-4 py-2 rounded hover:bg-gray-400">Reset</button>
                    </div>
                </form>

                <div class="flex justify-between items-center">
                    <h2 class="text-2xl font-bold mt-10 mb-4">Accounts List</h2>
                    <a href="<c:url value='/accounts/create_account.jsp' />" 
                   class="inline-block px-4 py-2 bg-green-600 text-white font-medium rounded hover:bg-green-700 shadow">
                    Create Account
                </a>
            </div>
            <c:if test="${not empty user.accountsList}">
                <div class="overflow-x-auto">
                    <table class="min-w-full border border-gray-200 rounded">
                        <thead class="bg-gray-200">
                            <tr>
                                <th class="px-4 py-2 border">Account Number</th>
                                <th class="px-4 py-2 border">Account Type</th>
                                <th class="px-4 py-2 border">Balance</th>
                                <th class="px-4 py-2 border">Currency</th>
                                <th class="px-4 py-2 border">Created At</th>
                            </tr>
                        </thead>
                        <tbody>
                            <c:forEach var="acc" items="${user.accountsList}">
                                <tr class="hover:bg-gray-50">
                                    <td class="px-4 py-2 border">${acc.accountNumber}</td>
                                    <td class="px-4 py-2 border">${acc.accountType}</td>
                                    <td class="px-4 py-2 border">${acc.balance}</td>
                                    <td class="px-4 py-2 border">${acc.currency}</td>
                                    <td class="px-4 py-2 border"><fmt:formatDate value="${acc.createdAt}" pattern="yyyy-MM-dd HH:mm:ss"/></td>
                                </tr>
                            </c:forEach>
                        </tbody>
                    </table>
                </div>
            </c:if>
            <c:if test="${empty user.accountsList}">
                <p class="text-gray-500">No accounts found for this user.</p>
            </c:if>
        </div>

    </body>
</html>
