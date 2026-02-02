<%@page import="entities.Users"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>User Dashboard</title>
    <!-- TailwindCSS CDN -->
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100 font-sans">

    <!-- Header -->
    <header class="bg-blue-600 text-white p-4 shadow-md">
        <h1 class="text-xl font-bold">User Dashboard</h1>
    </header>

    <!-- Main Content -->
    <main class="p-6">
        <div class="flex justify-between items-center mb-4">
            <h2 class="text-lg font-semibold">Users List</h2>
            <a href="addUser.jsp" class="bg-green-500 hover:bg-green-600 text-white px-4 py-2 rounded">Add User</a>
        </div>

        <div class="overflow-x-auto">
            <table class="min-w-full bg-white shadow-md rounded-lg overflow-hidden">
                <thead class="bg-gray-200">
                    <tr>
                        <th class="py-2 px-4 text-left">ID</th>
                        <th class="py-2 px-4 text-left">Full Name</th>
                        <th class="py-2 px-4 text-left">Email</th>
                        <th class="py-2 px-4 text-left">Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        List<Users> users = (List<Users>) request.getAttribute("usersList");
                        if(users != null && !users.isEmpty()) {
                            for (Users u : users) {
                    %>
                    <tr class="border-b hover:bg-gray-50">
                        <td class="py-2 px-4"><%= u.getId() %></td>
                        <td class="py-2 px-4"><%= u.getFullName() %></td>
                        <td class="py-2 px-4"><%= u.getEmail() %></td>
                        <td class="py-2 px-4 space-x-2">
                            <a href="viewUser.jsp?id=<%= u.getId() %>" class="bg-blue-500 hover:bg-blue-600 text-white px-3 py-1 rounded text-sm">View</a>
                            <a href="editUser.jsp?id=<%= u.getId() %>" class="bg-yellow-400 hover:bg-yellow-500 text-white px-3 py-1 rounded text-sm">Edit</a>
                            <a href="deleteUser?id=<%= u.getId() %>" class="bg-red-500 hover:bg-red-600 text-white px-3 py-1 rounded text-sm">Delete</a>
                        </td>
                    </tr>
                    <%
                            }
                        } else {
                    %>
                    <tr>
                        <td colspan="4" class="py-4 px-4 text-center text-gray-500">No users found.</td>
                    </tr>
                    <%
                        }
                    %>
                </tbody>
            </table>
        </div>
    </main>

</body>
</html>
