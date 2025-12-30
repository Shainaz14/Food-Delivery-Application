package com.tpa.servlets;

import java.io.IOException;
import java.sql.Timestamp;
import java.util.Collection;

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
import com.fda.model.Cart;
import com.fda.model.CartItem;
import com.fda.model.Orders;
import com.fda.model.Orderitem;
import com.fda.model.User;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        // Get logged-in user
        User user = (User) session.getAttribute("currentUser");
        if (user == null) {
            response.sendRedirect("login.html");
            return;
        }

        // Get cart from session
        Cart cart = (Cart) session.getAttribute("cart");
        if (cart == null || cart.getItems().isEmpty()) {
            response.sendRedirect("cart.jsp");
            return;
        }

        // Get checkout form data
        String address = request.getParameter("address");
        String paymentMode = request.getParameter("paymentMode");

        if (paymentMode == null || paymentMode.isEmpty()) {
            paymentMode = "COD";
        }

        // Update user's address
        user.setAddress(address);

        // DAO objects
        OrdersDAO ordersDAO = new OrdersDAOImpl();
        OrderItemDAO orderItemDAO = new OrderItemDAOImpl();

        try {
            // Create order
            Orders order = new Orders();
            order.setUserid(user.getUserid());
            order.setRestaurantid(cart.getRestaurantId());
            order.setOrderDate(new Timestamp(System.currentTimeMillis()));
            order.setTotalAmount(cart.getTotalPrice());
            order.setStatus("Pending");
            order.setPaymentMode(paymentMode);

            // Insert order and get generated orderId
            int orderId = ordersDAO.addOrder(order);

            if (orderId > 0) {
                Collection<CartItem> cartItems = cart.getItems();

                for (CartItem item : cartItems) {
                    Orderitem orderItem = new Orderitem();
                    orderItem.setOrderid(orderId);
                    orderItem.setMenuid(item.getId());
                    orderItem.setQuantity(item.getQuantity());
                    orderItem.setTotalPrice(item.getTotalPrice());

                    orderItemDAO.addOrderItem(orderItem);
                }

                // Clear cart
                session.removeAttribute("cart");

                request.setAttribute("message",
                        "Order placed successfully! Order ID: " + orderId);
                request.getRequestDispatcher("checkout.jsp").forward(request, response);

            } else {
                request.setAttribute("error", "Failed to place order. Please try again.");
                request.getRequestDispatcher("checkout.jsp").forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            request.setAttribute("error", "Something went wrong during checkout.");
            request.getRequestDispatcher("checkout.jsp").forward(request, response);
        }
    }
}
