package com.tpa.servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


import com.fda.model.Cart;
import com.fda.model.CartItem;
import com.fda.model.Menu;
import com.fda.dao.MenuDAO;
import com.fda.daoimpl.MenuDAOImpl;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Cart cart = (Cart) session.getAttribute("cart");

        if (cart == null) {
            cart = new Cart();
            session.setAttribute("cart", cart);
        }

        String action = request.getParameter("action");
        int menuId = Integer.parseInt(request.getParameter("itemId"));
        int quantity = 1;

        // Fetch Menu details from DB
        MenuDAO menuDAO = new MenuDAOImpl();
        Menu menu = menuDAO.getMenuById(menuId);

        if (menu == null) {
            response.sendRedirect("menu.jsp");
            return;
        }

        CartItem item = new CartItem();
        item.setId(menu.getMenuid());
        item.setName(menu.getItemName());
        item.setPrice(menu.getPrice());
        item.setQuantity(quantity);

        if ("add".equalsIgnoreCase(action)) {
            int restaurantId = Integer.parseInt(request.getParameter("restaurantId"));
            cart.addCartItem(item, restaurantId);

        } else if ("increase".equalsIgnoreCase(action)) {
            cart.updateCartItem(item, 1);

        } else if ("decrease".equalsIgnoreCase(action)) {
            cart.updateCartItem(item, -1);

        } else if ("remove".equalsIgnoreCase(action)) {
            cart.removeCartItem(item);
        }

        response.sendRedirect("cart.jsp");
    }
}
