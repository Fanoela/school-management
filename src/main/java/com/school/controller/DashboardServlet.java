package com.school.controller;

import java.io.IOException;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.HttpServlet;

import javax.servlet.annotation.*;
import javax.servlet.ServletException;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{

		req.getRequestDispatcher("/WEB-INF/views/dashboard.jsp").forward(req, resp);
	}
}
