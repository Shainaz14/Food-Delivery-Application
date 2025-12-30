package com.tpa.servlets;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.fda.daoimpl.UserDAOImpl;
import com.fda.model.User;

@WebServlet("/userlogin")
public class UserValidation extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void service(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {

        String usernameOrEmail = req.getParameter("usernameOrEmail");
        String password = req.getParameter("password");

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        UserDAOImpl dao = new UserDAOImpl();

        if (dao.validUser(usernameOrEmail, password)) {

            User user = dao.getUserByUsernameOrEmail(usernameOrEmail);

            HttpSession session = req.getSession();
            session.setAttribute("currentUser", user);

            // Redirect to home servlet
            res.sendRedirect("home");

        } else {
            out.println("<h3 style='color:red; text-align:center;'>Invalid username or password!</h3>");
            out.println("<a href='login.html'>Try again</a>");
        }
    }
}
