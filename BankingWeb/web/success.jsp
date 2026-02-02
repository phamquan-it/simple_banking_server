<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Success Page</title>
    <!-- Tailwind CSS CDN -->
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-green-50 flex items-center justify-center min-h-screen">

    <div class="bg-white p-8 rounded shadow-md w-full max-w-md text-center">
        <h1 class="text-3xl font-bold text-green-600 mb-4">Success!</h1>
        <p class="text-gray-700 mb-6">Your operation was completed successfully.</p>
        <a href="<c:url value='/' />" 
           class="inline-block bg-green-600 text-white px-6 py-2 rounded hover:bg-green-700">
            Go to Home
        </a>
    </div>

</body>
</html>
