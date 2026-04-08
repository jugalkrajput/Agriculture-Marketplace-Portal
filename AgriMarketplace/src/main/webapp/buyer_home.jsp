<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.agri.model.User" %>
<%@ page import="com.agri.model.Product" %>
<%@ page import="com.agri.model.Order" %>
<%@ page import="java.util.List" %>

<%
    // 1. Check Login
    User user = (User) session.getAttribute("user");
    if (user == null) {
        response.sendRedirect("login.jsp");
        return;
    }
    
    // 2. Get Attributes from Servlet
    List<Product> products = (List<Product>) request.getAttribute("productList");
    List<Order> myOrders = (List<Order>) request.getAttribute("myOrders");
%>

<!DOCTYPE html>
<html>
<head>
    <title>Buyer Dashboard</title>
    <a href="BuyerOrderServlet" class="btn btn-blue">My Purchase History</a>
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
        .msg { color: green; font-weight: bold; padding: 10px; }
        .section-title { border-bottom: 2px solid #28a745; padding-bottom: 5px; margin-top: 30px; }
    </style>
</head>
<body>

    <div class="header">
        <h2>Buyer Panel - Welcome, <%= user.getName() %></h2>
        <div>
            <a href="ProductServlet" class="btn btn-blue">Refresh Products</a>
            <a href="logout.jsp" style="color: white; margin-left: 15px;">Logout</a>
        </div>
    </div>

    <div class="container">
        
        <%-- Order Success Message --%>
        <p class="msg">${orderMsg}</p>

        <!-- SECTION 1: Available Products -->
        <h3 class="section-title">Available Products for Sale</h3>
        <table>
            <tr>
                <th>Crop Name</th>
                <th>Available Qty</th>
                <th>Price (per unit)</th>
                <th>Farmer</th>
                <th>Action</th>
            </tr>
            <%
                if (products != null && !products.isEmpty()) {
                    for (Product p : products) {
            %>
            <tr>
                <td><strong><%= p.getCropName() %></strong></td>
                <td><%= p.getQuantity() %></td>
                <td>Rs. <%= p.getPrice() %></td>
                <td><%= p.getFarmerName() %></td>
                <td>
                    <form action="OrderServlet" method="post" style="display:flex; gap:5px; align-items:center;">
                        <input type="number" name="quantity" value="1" min="1" required style="width: 60px; padding: 5px;">
                        <input type="hidden" name="productId" value="<%= p.getProductId() %>">
                        <input type="hidden" name="farmerId" value="<%= p.getFarmerId() %>">
                        <button type="submit" class="btn btn-green">Buy Now</button>
                    </form>
                </td>
            </tr>
            <%
                    }
                } else {
            %>
            <tr>
                <td colspan="5" style="text-align:center; color:red;">No products available right now.</td>
            </tr>
            <%
                }
            %>
        </table>

        <!-- SECTION 2: My Purchase History -->
        <h3 class="section-title">My Purchase History</h3>
        <table>
            <tr>
                <th>Order ID</th>
                <th>Product</th>
                <th>Farmer</th>
                <th>Quantity Ordered</th>
                <th>Status</th>
            </tr>
            <%
                if (myOrders != null && !myOrders.isEmpty()) {
                    for (Order o : myOrders) {
            %>
            <tr>
                <td>#<%= o.getOrderId() %></td>
                <td><%= o.getCropName() %></td>
                <td><%= o.getFarmerName() %></td>
                <td><%= o.getQuantity() %></td>
                <td style="color:blue; font-weight:bold;"><%= o.getStatus() %></td>
            </tr>
            <%
                    }
                } else {
            %>
            <tr>
                <td colspan="5" style="text-align:center;">You have not made any purchases yet.</td>
            </tr>
            <%
                }
            %>
        </table>

    </div>

</body>
</html>