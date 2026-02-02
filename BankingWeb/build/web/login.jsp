<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="UTF-8">
        <title>Login Page</title>
        <!-- Tailwind CDN -->
        <script src="https://cdn.tailwindcss.com"></script>
    </head>
    <body class="bg-gray-100 flex items-center justify-center min-h-screen">

        <div class="w-full max-w-sm bg-white p-6 rounded shadow">
            <h2 class="text-2xl font-bold text-center mb-6">Login</h2>

            <form method="POST" action="j_security_check" class="space-y-4">
                <div>
                    <label for="username" class="block font-medium mb-1">Username</label>
                    <input type="text" id="username" name="j_username" required
                           class="w-full border border-gray-300 rounded px-3 py-2 focus:outline-none focus:ring-2 focus:ring-blue-500"/>
                </div>

                <div>
                    <label for="password" class="block font-medium mb-1">Password</label>
                    <input type="password" id="password" name="j_password" required
                           class="w-full border border-gray-300 rounded px-3 py-2 focus:outline-none focus:ring-2 focus:ring-blue-500"/>
                </div>

                <div class="flex flex-col space-y-2">
                    <button type="submit" class="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700 shadow">
                        Login
                    </button>



                    <a href="<c:url value='/register.jsp' />" 
                       class="text-center bg-green-600 text-white px-4 py-2 rounded hover:bg-green-700">
                        Register
                    </a>
                    <a href="<c:url value='/' />" 
                       class="text-center bg-gray-300 text-gray-700 px-4 py-2 rounded hover:bg-gray-400">
                        Home
                    </a>
                </div>
            </form>
        </div>

    </body>
</html>
