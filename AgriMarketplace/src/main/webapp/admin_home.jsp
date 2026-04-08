<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.agri.model.User, java.util.List" %>

<%
    // 1. Check if user is logged in AND is Admin
    User user = (User) session.getAttribute("user");
    if (user == null || !"Admin".equals(user.getRole())) {
        response.sendRedirect("login.jsp");
        return; // CRITICAL: Stop execution here
    }
    
    // 2. Get user list
    List<User> userList = (List<User>) request.getAttribute("userList");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Admin Dashboard</title>
    <style>
        body { font-family: sans-serif; margin: 0; background: #ecf0f1; }
        .header { background: #2c3e50; color: white; padding: 20px; display: flex; justify-content: space-between; align-items: center; }
        .container { margin: 20px; background: white; padding: 20px; border-radius: 5px; box-shadow: 0 0 5px rgba(0,0,0,0.1); }
        table { width: 100%; border-collapse: collapse; margin-top: 15px; }
        th, td { border: 1px solid #ccc; padding: 12px; text-align: left; }
        th { background-color: #34495e; color: white; }
        .btn { padding: 8px 15px; color: white; text-decoration: none; border-radius: 4px; font-size: 14px; }
        .btn-danger { background-color: #e74c3c; }
        .btn-danger:hover { background-color: #c0392b; }
    </style>
</head>
<body>

    <div class="header">
        <h2>Admin Control Panel</h2>
        <div>
            Logged in as: <strong><%= user.getName() %></strong> | 
            <a href="logout.jsp" style="color:white; text-decoration:underline;">Logout</a>
        </div>
    </div>

    <div class="container">
        <h3>Manage Users</h3>
        
        <!-- Link to refresh data -->
        <a href="AdminServlet" class="btn" style="background:#3498db; margin-bottom:10px; display:inline-block;">Refresh List</a>

        <table>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Email</th>
                <th>Phone</th>
                <th>Role</th>
                <th>Action</th>
            </tr>
            <%
                // 3. Check if list is not null
                if (userList != null && !userList.isEmpty()) {
                    for (User u : userList) {
            %>
            <tr>
                <td><%= u.getId() %></td>
                <td><%= u.getName() %></td>
                <td><%= u.getEmail() %></td>
                <td><%= u.getPhone() %></td>
                <td><%= u.getRole() %></td>
                <td>
                    <a href="AdminServlet?action=deleteUser&id=<%= u.getId() %>" 
                       class="btn btn-danger" 
                       onclick="return confirm('Are you sure you want to delete this user?');">
                       Delete
                    </a>
                </td>
            </tr>
            <%
                    }
                } else {
            %>
            <tr>
                <td colspan="6" style="text-align:center;">No users found in database.</td>
            </tr>
            <%
                }
            %>
        </table>
    </div>

</body>
</html>