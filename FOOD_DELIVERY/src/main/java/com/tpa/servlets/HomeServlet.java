package com.tpa.servlets;

import java.io.IOException;

import java.util.Collections;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.fda.dao.RestaurantDAO;
import com.fda.daoimpl.RestaurantDAOImpl;
import com.fda.model.Restaurant;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {

	// private static final long serialVersionUID = 1L;

	// @Override
	//protected void service(HttpServletRequest request, HttpServletResponse response)
	//  throws ServletException, IOException {

	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)throws ServletException, IOException{
		// Create DAO instance
		RestaurantDAO restaurantDAO = new RestaurantDAOImpl();

		// Fetch all restaurants from the database
		List<Restaurant> restaurants = restaurantDAO.getAllRestaurants();

		// Shuffle restaurants for random display
		Collections.shuffle(restaurants);

		// Add data to request scope
		request.setAttribute("restaurants", restaurants);

		// Forward to home.jsp
		request.getRequestDispatcher("home.jsp").forward(request, response);
	}
}
