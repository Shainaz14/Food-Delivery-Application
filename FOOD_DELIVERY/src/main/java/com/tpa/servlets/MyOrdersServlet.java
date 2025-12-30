package com.tpa.servlets;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.fda.dao.OrdersDAO;
import com.fda.dao.OrderItemDAO;
import com.fda.daoimpl.OrdersDAOImpl;
import com.fda.daoimpl.OrderItemDAOImpl;
import com.fda.model.Orders;
import com.fda.model.User;

@WebServlet("/myorders")
public class MyOrdersServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        User user = (User) session.getAttribute("currentUser");
        if (user == null) {
            response.sendRedirect("login.html");
            return;
        }

        OrdersDAO ordersDAO = new OrdersDAOImpl();
        OrderItemDAO orderItemDAO = new OrderItemDAOImpl();

        // Fetch all orders for logged-in user
        List<Orders> orders = ordersDAO.getOrdersByUserId(user.getUserid());

        // Set attributes for JSP
        request.setAttribute("orders", orders);
        request.setAttribute("orderItemDAO", orderItemDAO);

        // Forward to orders.jsp
        request.getRequestDispatcher("orders.jsp").forward(request, response);
    }
}
