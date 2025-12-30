package com.tpa.servlets;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.fda.daoimpl.MenuDAOImpl;
import com.fda.model.Menu;

@WebServlet("/MenuServlet")
public class MenuServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        // Step 1: try to get restaurantId from request
        String restIdParam = request.getParameter("restaurantId");

        // Step 2: fallback to session if null
        if ((restIdParam == null || restIdParam.isEmpty())
                && session.getAttribute("restaurantId") != null) {
            restIdParam = session.getAttribute("restaurantId").toString();
        }

        // Step 3: if still null → redirect to menu.jsp
        if (restIdParam == null || restIdParam.isEmpty()) {
            response.sendRedirect("menu.jsp");
            return;
        }

        int restaurantId = Integer.parseInt(restIdParam);

        // Save in session for future use
        session.setAttribute("restaurantId", restaurantId);

        // Fetch menu items
        MenuDAOImpl menuDAO = new MenuDAOImpl();
        List<Menu> menuItems = menuDAO.getMenusByRestaurantId(restaurantId);

        request.setAttribute("menuItems", menuItems);

        // Forward to Menu.jsp
        RequestDispatcher dispatcher = request.getRequestDispatcher("Menu.jsp");
        dispatcher.forward(request, response);
    }
}
