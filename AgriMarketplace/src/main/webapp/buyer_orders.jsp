<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="com.agri.model.User, com.agri.model.Order, java.util.List" %>
<%
    User user = (User) session.getAttribute("user");
    if (user == null) { response.sendRedirect("login.jsp"); return; }
    List<Order> myOrders = (List<Order>) request.getAttribute("myOrders");
%>
<!DOCTYPE html>
<html>
<head>
    <title>My Purchases</title>
    <style>
        body{font-family:sans-serif; background:#f4f4f4;} 
        .box{width:80%; margin:50px auto; background:white; padding:20px; border-radius:5px;}
        table{width:100%; border-collapse:collapse; margin-top:20px;}
        th,td{border:1px solid #ddd; padding:10px; text-align:left;}
        th{background:#007bff; color:white;}
    </style>
</head>
<body>
    <div class="box">
        <h2>My Purchase History</h2>
        <a href="ProductServlet">Back to Products</a> | <a href="logout.jsp">Logout</a>
        <table>
            <tr><th>Order ID</th><th>Product</th><th>Farmer</th><th>Qty</th><th>Status</th></tr>
            <%
                if(myOrders != null && !myOrders.isEmpty()){
                    for(Order o : myOrders){
            %>
            <tr>
                <td>#<%= o.getOrderId() %></td>
                <td><%= o.getCropName() %></td>
                <td><%= o.getFarmerName() %></td>
                <td><%= o.getQuantity() %></td>
                <td style="color:<%= "Approved".equals(o.getStatus()) ? "green" : "red" %>;">
                    <b><%= o.getStatus() %></b>
                </td>
            </tr>
            <%
                    }
                } else {
            %>
            <tr><td colspan="5">No purchases found.</td></tr>
            <%
                }
            %>
        </table>
    </div>
</body>
</html>