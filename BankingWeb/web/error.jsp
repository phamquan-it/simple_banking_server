<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Error Page</title>
    <!-- Tailwind CSS CDN -->
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100 flex items-center justify-center h-screen">

    <div class="bg-white p-8 rounded shadow-md text-center max-w-md">
        <h1 class="text-3xl font-bold text-red-600 mb-4">Error!</h1>
        <p class="text-gray-700 mb-6">Something went wrong. Please try again.</p>
        <div class="flex justify-center space-x-4">
            <button onclick="history.back()" 
                    class="bg-gray-300 text-gray-800 px-4 py-2 rounded hover:bg-gray-400">
                Go Back
            </button>
            <a href="<c:url value='/' />" 
               class="bg-blue-600 text-white px-4 py-2 rounded hover:bg-blue-700">
                Home
            </a>
        </div>
    </div>

</body>
</html>
