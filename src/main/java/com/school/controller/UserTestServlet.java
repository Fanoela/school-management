package com.school.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.annotation.*;


import com.school.model.User;
import com.school.dao.UserDao;

@WebServlet("/usertest")
public class UserTestServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
	throws ServletException, IOException
	{
		resp.setContentType("text/plain");
		try {
			String usn = "admin";
			User u = new UserDao().findByUsername(usn);
			if (u == null) {
				resp.getWriter().println("User " + usn + " not found");
			}
			else {
				resp.getWriter().println(u.getFullName() + " " + u.getRole());
			}
		
		} catch (SQLException e) {
		resp.getWriter().println("DB error : " + e.getMessage());	
		}
		}
	}
