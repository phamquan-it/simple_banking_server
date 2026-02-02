<%-- 
    Document   : index
    Created on : Sep 26, 2025, 6:17:01 PM
    Author     : phamquan
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>BankPress Dashboard</title>
    <script src="https://cdn.tailwindcss.com"></script>
</head>
<body class="bg-gray-100 font-sans text-gray-900">

<!-- Sidebar -->
<div class="flex">
    <aside class="w-64 bg-white h-screen shadow-md">
        <div class="p-6 text-2xl font-bold text-blue-600">BankPress</div>
        <nav class="mt-6">
            <a href="/dashboard" class="block py-3 px-6 hover:bg-blue-50 rounded-lg">Dashboard</a>
            <a href="/user" class="block py-3 px-6 hover:bg-blue-50 rounded-lg">Users</a>
            <a href="/account" class="block py-3 px-6 hover:bg-blue-50 rounded-lg">Accounts</a>
            <a href="/transaction" class="block py-3 px-6 hover:bg-blue-50 rounded-lg">Transactions</a>
            <a href="/report" class="block py-3 px-6 hover:bg-blue-50 rounded-lg">Reports</a>
            <a href="/setting" class="block py-3 px-6 hover:bg-blue-50 rounded-lg">Settings</a>
        </nav>
    </aside>

    <!-- Main Content -->
    <div class="flex-1 p-6">
        <!-- Header -->
        <div class="flex justify-between items-center mb-6">
            <h1 class="text-3xl font-bold">Dashboard</h1>
            <div class="flex items-center space-x-4">
                <div class="text-gray-600">Admin</div>
                <img src="https://i.pravatar.cc/40" class="rounded-full" alt="avatar">
            </div>
        </div>

        <!-- Key Metrics -->
        <div class="grid grid-cols-1 md:grid-cols-3 gap-6 mb-8">
            <div class="bg-white p-6 rounded-xl shadow flex flex-col">
                <span class="text-gray-500">Total Users</span>
                <span class="text-2xl font-bold mt-2">1,234</span>
            </div>
            <div class="bg-white p-6 rounded-xl shadow flex flex-col">
                <span class="text-gray-500">Active Accounts</span>
                <span class="text-2xl font-bold mt-2">567</span>
            </div>
            <div class="bg-white p-6 rounded-xl shadow flex flex-col">
                <span class="text-gray-500">Total Transactions</span>
                <span class="text-2xl font-bold mt-2">3,890</span>
            </div>
        </div>

        <!-- Charts / Graphs Section -->
        <div class="grid grid-cols-1 md:grid-cols-2 gap-6 mb-8">
            <div class="bg-white p-6 rounded-xl shadow">
                <h2 class="font-bold mb-4">Transactions Over Time</h2>
                <canvas id="transactionsChart" class="w-full h-64 bg-gray-50 rounded-lg"></canvas>
            </div>
            <div class="bg-white p-6 rounded-xl shadow">
                <h2 class="font-bold mb-4">New Users</h2>
                <canvas id="usersChart" class="w-full h-64 bg-gray-50 rounded-lg"></canvas>
            </div>
        </div>

        <!-- Recent Transactions Table -->
        <div class="bg-white p-6 rounded-xl shadow">
            <h2 class="font-bold mb-4">Recent Transactions</h2>
            <div class="overflow-x-auto">
                <table class="min-w-full text-left">
                    <thead class="border-b">
                        <tr>
                            <th class="px-4 py-2">ID</th>
                            <th class="px-4 py-2">User</th>
                            <th class="px-4 py-2">Account</th>
                            <th class="px-4 py-2">Amount</th>
                            <th class="px-4 py-2">Date</th>
                            <th class="px-4 py-2">Status</th>
                        </tr>
                    </thead>
                    <tbody>
                        <tr class="border-b hover:bg-gray-50">
                            <td class="px-4 py-2">1001</td>
                            <td class="px-4 py-2">John Doe</td>
                            <td class="px-4 py-2">123-456</td>
                            <td class="px-4 py-2">$1,200</td>
                            <td class="px-4 py-2">2025-09-26</td>
                            <td class="px-4 py-2 text-green-600 font-semibold">Success</td>
                        </tr>
                        <tr class="border-b hover:bg-gray-50">
                            <td class="px-4 py-2">1002</td>
                            <td class="px-4 py-2">Jane Smith</td>
                            <td class="px-4 py-2">456-789</td>
                            <td class="px-4 py-2">$500</td>
                            <td class="px-4 py-2">2025-09-25</td>
                            <td class="px-4 py-2 text-red-600 font-semibold">Failed</td>
                        </tr>
                        <!-- more rows -->
                    </tbody>
                </table>
            </div>
        </div>

    </div>
</div>

<!-- Optional: Chart.js -->
<script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
<script>
    // Example chart data
    const ctx1 = document.getElementById('transactionsChart').getContext('2d');
    const transactionsChart = new Chart(ctx1, {
        type: 'line',
        data: {
            labels: ['Sep 20','Sep 21','Sep 22','Sep 23','Sep 24','Sep 25'],
            datasets: [{
                label: 'Transactions',
                data: [10, 20, 15, 25, 30, 28],
                backgroundColor: 'rgba(59, 130, 246, 0.2)',
                borderColor: 'rgba(59, 130, 246, 1)',
                borderWidth: 2,
                tension: 0.4
            }]
        }
    });

    const ctx2 = document.getElementById('usersChart').getContext('2d');
    const usersChart = new Chart(ctx2, {
        type: 'bar',
        data: {
            labels: ['Sep 20','Sep 21','Sep 22','Sep 23','Sep 24','Sep 25'],
            datasets: [{
                label: 'New Users',
                data: [5, 8, 7, 6, 9, 10],
                backgroundColor: 'rgba(16, 185, 129, 0.7)',
            }]
        }
    });
</script>

</body>
</html>
