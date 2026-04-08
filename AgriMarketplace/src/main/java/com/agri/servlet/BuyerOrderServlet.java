package com.agri.servlet;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import com.agri.dao.OrderDAO;
import com.agri.model.Order;
import com.agri.model.User;

@WebServlet("/BuyerOrderServlet")
public class BuyerOrderServlet extends HttpServlet {
    OrderDAO dao = new OrderDAO();

    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User buyer = (User) session.getAttribute("user");
        
        List<Order> myOrders = dao.getBuyerOrders(buyer.getId());
        req.setAttribute("myOrders", myOrders);
        req.getRequestDispatcher("buyer_orders.jsp").forward(req, res);
    }
}