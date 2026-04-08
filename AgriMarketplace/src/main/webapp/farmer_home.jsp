<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.agri.model.User, com.agri.model.Product, com.agri.model.Order, java.util.List" %>

<%
    // 1. Check Login
    User user = (User) session.getAttribute("user");
    if (user == null || !"Farmer".equals(user.getRole())) {
        response.sendRedirect("login.jsp");
        return;
    }
    
    // 2. Get Data from Servlet
    List<Product> myProducts = (List<Product>) request.getAttribute("myProducts");
    List<Order> salesList = (List<Order>) request.getAttribute("salesList");
    // Note: You might need to fetch 'myProducts' via a separate call or servlet if not passed in AuthServlet.
    // For now, we assume AuthServlet passes 'salesList'.
%>

<!DOCTYPE html>
<html>
<head>
    <title>Farmer Dashboard</title>
    <style>
        body { font-family: sans-serif; margin: 0; background: #f4f4f4; }
        .header { background: #28a745; color: white; padding: 15px; display: flex; justify-content: space-between; align-items: center; }
        .container { width: 90%; margin: 20px auto; background: white; padding: 20px; border-radius: 8px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }
        table { width: 100%; border-collapse: collapse; margin-top: 15px; }
        th, td { border: 1px solid #ddd; padding: 10px; text-align: left; }
        th { background-color: #343a40; color: white; }
        .btn { padding: 8px 15px; color: white; border: none; cursor: pointer; border-radius: 4px; text-decoration: none; }
        .btn-green { background-color: #28a745; }
        .btn-blue { background-color: #007bff; }
        .btn-red { background-color: #dc3545; }
        .form-box { background: #f9f9f9; padding: 15px; border: 1px solid #ddd; margin-bottom: 30px; }
        input, select, textarea { width: 100%; padding: 8px; margin: 5px 0; box-sizing: border-box; }
        .section-title { border-bottom: 2px solid #28a745; padding-bottom: 5px; margin-top: 30px; }
        .msg { padding: 10px; margin-bottom: 10px; }
        .success { color: green; border: 1px solid green; background: #eaffea; }
        .error { color: red; border: 1px solid red; background: #ffeaea; }
    </style>
</head>
<body>

    <div class="header">
        <h2>Farmer Panel - Welcome, <%= user.getName() %></h2>
        <div>
            <a href="AuthServlet" style="color:white; text-decoration:none; margin-right:15px;">Dashboard</a>
            <a href="logout.jsp" style="color:white;">Logout</a>
        </div>
    </div>

    <div class="container">
        
        <!-- Messages -->
        <% if(request.getAttribute("msg") != null) { %>
            <p class="msg success">${msg}</p>
        <% } %>
        <% if(request.getAttribute("error") != null) { %>
            <p class="msg error">${error}</p>
        <% } %>

        <!-- SECTION 1: Add New Product -->
        <h3 class="section-title">Add New Crop for Sale</h3>
        <div class="form-box">
            <form action="ProductServlet" method="post">
                <input type="hidden" name="action" value="add">
                
                <label>Crop Name:</label>
                <input type="text" name="crop_name" placeholder="e.g. Wheat, Rice" required>
                
                <div style="display:flex; gap:10px;">
                    <div style="width:50%">
                        <label>Quantity (Number only):</label>
                        <input type="number" name="quantity" placeholder="e.g. 50" required>
                    </div>
                    <div style="width:50%">
                        <label>Price (per unit):</label>
                        <input type="number" step="0.01" name="price" placeholder="e.g. 200.00" required>
                    </div>
                </div>
                
                <label>Description:</label>
                <textarea name="description" rows="3" placeholder="Quality, harvest date, etc."></textarea>
                
                <button type="submit" class="btn btn-green" style="margin-top:10px;">Add Product</button>
            </form>
        </div>

        <!-- SECTION 2: My Sales (Incoming Orders) -->
        <h3 class="section-title">My Sales & Orders</h3>
        <table>
            <thead>
                <tr>
                    <th>Order ID</th>
                    <th>Crop Name</th>
                    <th>Buyer Name</th>
                    <th>Qty Ordered</th>
                    <th>Status</th>
                    <th>Action</th>
                </tr>
            </thead>
            <tbody>
                <%
                    if (salesList != null && !salesList.isEmpty()) {
                        for (Order o : salesList) {
                %>
                <tr>
                    <td>#<%= o.getOrderId() %></td>
                    <td><%= o.getCropName() %></td>
                    <td><%= o.getBuyerName() %></td>
                    <td><%= o.getQuantity() %></td>
                    <td>
                        <% 
                            String statusColor = "blue";
                            if("Approved".equals(o.getStatus())) statusColor = "green";
                            if("Rejected".equals(o.getStatus())) statusColor = "red";
                        %>
                        <b style="color:<%= statusColor %>;"><%= o.getStatus() %></b>
                    </td>
                    <td>
                        <% if ("Pending".equals(o.getStatus())) { %>
                            <a href="FarmerOrderServlet?action=approve&id=<%= o.getOrderId() %>" class="btn btn-green" style="padding:5px 10px; font-size:12px;">Approve</a>
                            <a href="FarmerOrderServlet?action=reject&id=<%= o.getOrderId() %>" class="btn btn-red" style="padding:5px 10px; font-size:12px;">Reject</a>
                        <% } else { %>
                            <span style="color:gray; font-size:12px;">Action Completed</span>
                        <% } %>
                    </td>
                </tr>
                <%
                        }
                    } else {
                %>
                <tr>
                    <td colspan="6" style="text-align:center;">No sales yet.</td>
                </tr>
                <%
                    }
                %>
            </tbody>
        </table>

    </div>

</body>
</html>