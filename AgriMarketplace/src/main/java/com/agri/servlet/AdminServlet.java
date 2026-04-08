package com.agri.servlet;

import com.agri.dao.AdminDAO;
import com.agri.model.User;
import com.agri.model.Product;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/AdminServlet")
public class AdminServlet extends HttpServlet {
    
    AdminDAO adminDAO = new AdminDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String action = req.getParameter("action");
        
        // Handle Delete Actions
        if ("deleteUser".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            adminDAO.deleteUser(id);
        } else if ("deleteProduct".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            adminDAO.deleteProduct(id);
        }

        // Always load fresh data for the dashboard
        List<User> users = adminDAO.getAllUsers();
        List<Product> products = adminDAO.getAllProductsAdmin();

        req.setAttribute("userList", users);
        req.setAttribute("productList", products);
        
        req.getRequestDispatcher("admin_home.jsp").forward(req, res);
    }
}