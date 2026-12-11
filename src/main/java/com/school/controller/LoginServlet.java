package com.school.controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import org.mindrot.jbcrypt.BCrypt;

import com.school.dao.UserDao;
import com.school.model.User;

@WebServlet("/login")
public class LoginServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		HttpSession session = req.getSession(false);
		
		if (session != null && session.getAttribute("user") != null) {
			resp.sendRedirect(req.getContextPath() + "/dashboard");
			return;
		}
		
		req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req, resp);
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
		String username = req.getParameter("username");
		String password = req.getParameter("password");
		
		try {
			User user = new UserDao().findByUsername(username);
			if (user != null && BCrypt.checkpw(password, user.getPasswordHash())) {
				req.getSession().setAttribute("user", user);
				resp.sendRedirect(req.getContextPath() + "/dashboard");
			}
			else {
				req.setAttribute("error", "Wrong username or password");
				req.getRequestDispatcher("/WEB-INF/views/login.jsp").forward(req,resp);
			}
		} catch (SQLException e) {
			throw new ServletException(e);
		}
	}
}
	
	
