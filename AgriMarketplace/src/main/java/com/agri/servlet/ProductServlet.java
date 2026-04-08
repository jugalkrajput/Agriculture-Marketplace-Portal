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

@WebServlet("/ProductServlet")
public class ProductServlet extends HttpServlet {
    
    ProductDAO productDAO = new ProductDAO();
    OrderDAO orderDAO = new OrderDAO();

    // This handles viewing products and loading history for Buyer
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        // Security Check
        if (user == null) {
            res.sendRedirect("login.jsp");
            return;
        }

        // 1. Load Products
        List<Product> products = productDAO.getAllProducts();
        req.setAttribute("productList", products);

        // 2. Load Order History (This was missing previously)
        List<Order> myOrders = orderDAO.getBuyerOrders(user.getId());
        req.setAttribute("myOrders", myOrders);

        // 3. Forward to Buyer Home
        req.getRequestDispatcher("buyer_home.jsp").forward(req, res);
    }

    // This handles adding products by Farmer
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String action = req.getParameter("action");
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        if ("add".equals(action) && user != null && "Farmer".equals(user.getRole())) {
            Product p = new Product();
            p.setFarmerId(user.getId());
            p.setCropName(req.getParameter("crop_name"));
            p.setQuantity(req.getParameter("quantity"));
            p.setPrice(Double.parseDouble(req.getParameter("price")));
            p.setDescription(req.getParameter("description"));

            if (productDAO.addProduct(p)) {
                req.setAttribute("msg", "Product Added Successfully!");
            } else {
                req.setAttribute("error", "Failed to add product.");
            }
            
            // Reload farmer's sales list for dashboard
            List<Order> sales = orderDAO.getFarmerOrders(user.getId());
            req.setAttribute("salesList", sales);
            
            req.getRequestDispatcher("farmer_home.jsp").forward(req, res);
        } else {
            // If not a farmer or invalid action, redirect to login
            res.sendRedirect("login.jsp");
        }
    }
}