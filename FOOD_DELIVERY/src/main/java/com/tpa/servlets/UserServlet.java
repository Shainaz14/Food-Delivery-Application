package com.tpa.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.fda.daoimpl.UserDAOImpl;
import com.fda.model.User;

@WebServlet("/userservlet")
public class UserServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        // Get form data
        String name = req.getParameter("name");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String email = req.getParameter("email");
        String phone = req.getParameter("phone");
        String address = req.getParameter("address"); // optional

        // Create User object
        User user = new User(0, name, username, password, email, phone, address, null, null);

        // DAO call
        UserDAOImpl dao = new UserDAOImpl();
        boolean result = dao.registerUser(user);

        // Response
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();

        if (result) {
            out.println("<h2 style='color:green;'>Hey " + name + ", Registration Successful!</h2>");
            out.println("<a href='login.html'>Click here to login</a>");
        } else {
            out.println("<h2 style='color:red;'>" + name + ", Something went wrong. Please try again!</h2>");
            out.println("<a href='register.html'>Go back</a>");
        }
    }
}
