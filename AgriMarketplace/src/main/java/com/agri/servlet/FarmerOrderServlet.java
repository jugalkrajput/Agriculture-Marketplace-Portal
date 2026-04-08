package com.agri.servlet;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.agri.dao.OrderDAO;
import com.agri.model.Order;
import com.agri.model.User;

@WebServlet("/FarmerOrderServlet")
public class FarmerOrderServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    OrderDAO dao = new OrderDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User farmer = (User) session.getAttribute("user");
        
        // Security Check: Ensure user is logged in and is a Farmer
        if (farmer == null || !"Farmer".equals(farmer.getRole())) {
            res.sendRedirect("login.jsp");
            return;
        }

        String action = req.getParameter("action");
        
        if ("approve".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            dao.approveOrder(id);
        } else if ("reject".equals(action)) {
            int id = Integer.parseInt(req.getParameter("id"));
            dao.rejectOrder(id); // This now restores the quantity
        }

        // Reload the sales list to reflect changes
        List<Order> sales = dao.getFarmerOrders(farmer.getId());
        req.setAttribute("salesList", sales);
        
        // Forward back to the farmer home page
        req.getRequestDispatcher("farmer_home.jsp").forward(req, res);
    }
}