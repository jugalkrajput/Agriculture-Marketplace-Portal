package com.agri.servlet;

import com.agri.dao.OrderDAO;
import com.agri.dao.ProductDAO;
import com.agri.model.Order;
import com.agri.model.Product;
import com.agri.model.User;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/OrderServlet")
public class OrderServlet extends HttpServlet {
    
    OrderDAO orderDAO = new OrderDAO();
    ProductDAO productDAO = new ProductDAO();

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        try {
            HttpSession session = req.getSession();
            User buyer = (User) session.getAttribute("user");
            
            if (buyer == null) {
                res.sendRedirect("login.jsp");
                return;
            }

            int productId = Integer.parseInt(req.getParameter("productId"));
            int farmerId = Integer.parseInt(req.getParameter("farmerId"));
            int orderQty = Integer.parseInt(req.getParameter("quantity")); // User input

            boolean success = orderDAO.placeOrder(buyer.getId(), productId, farmerId, orderQty);
            
            if (success) {
                req.setAttribute("orderMsg", "Order Placed Successfully!");
            } else {
                req.setAttribute("orderMsg", "Error: Not enough stock or invalid quantity.");
            }
            
            // Reload data for buyer home
            List<Product> products = productDAO.getAllProducts();
            req.setAttribute("productList", products);
            
            // Load buyer's order history
            List<Order> myOrders = orderDAO.getBuyerOrders(buyer.getId());
            req.setAttribute("myOrders", myOrders);
            
            req.getRequestDispatcher("buyer_home.jsp").forward(req, res);

        } catch (Exception e) {
            e.printStackTrace();
            throw new ServletException("Order failed: " + e.getMessage());
        }
    }
    
    // Method to just view orders if needed
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User buyer = (User) session.getAttribute("user");
        if(buyer != null) {
            List<Order> myOrders = orderDAO.getBuyerOrders(buyer.getId());
            req.setAttribute("myOrders", myOrders);
            req.getRequestDispatcher("buyer_home.jsp").forward(req, res);
        }
    }
}