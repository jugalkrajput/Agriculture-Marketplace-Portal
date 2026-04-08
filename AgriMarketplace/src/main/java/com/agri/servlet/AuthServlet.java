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
import com.agri.dao.UserDAO;
import com.agri.model.Order;
import com.agri.model.User;

@WebServlet("/AuthServlet")
public class AuthServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    
    UserDAO dao = new UserDAO();
    OrderDAO orderDAO = new OrderDAO();

    // Handle Direct URL Access (GET Request)
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        // If user is already logged in, send to home, else login page
        HttpSession session = req.getSession(false);
        if (session != null && session.getAttribute("user") != null) {
            res.sendRedirect("login.jsp"); 
        } else {
            res.sendRedirect("login.jsp");
        }
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String action = req.getParameter("action");

        // -------------------- LOGIN LOGIC --------------------
        if ("login".equals(action)) {
            String email = req.getParameter("email");
            String pass = req.getParameter("password");
            User user = dao.login(email, pass);

            if (user != null) {
                HttpSession session = req.getSession();
                session.setAttribute("user", user);

                if ("Farmer".equals(user.getRole())) {
                    List<Order> sales = orderDAO.getFarmerOrders(user.getId());
                    req.setAttribute("salesList", sales);
                    req.getRequestDispatcher("farmer_home.jsp").forward(req, res);
                    
                } else if ("Buyer".equals(user.getRole())) {
                    res.sendRedirect("ProductServlet");
                    
                } else if ("Admin".equals(user.getRole())) {
                    res.sendRedirect("AdminServlet");
                    
                } else {
                    res.sendRedirect("login.jsp");
                }
            } else {
                req.setAttribute("error", "Invalid Email or Password");
                req.getRequestDispatcher("login.jsp").forward(req, res);
            }
        } 
        // -------------------- REGISTER LOGIC --------------------
        else if ("register".equals(action)) {
            User u = new User();
            u.setName(req.getParameter("name"));
            u.setEmail(req.getParameter("email"));
            u.setPhone(req.getParameter("phone"));
            u.setPassword(req.getParameter("password"));
            u.setRole(req.getParameter("role"));

            if (dao.register(u)) {
                res.sendRedirect("login.jsp?msg=success");
            } else {
                res.sendRedirect("register.jsp?msg=error");
            }
        }
    }
}