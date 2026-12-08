package com.school.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

import javax.servlet.annotation.*;
import javax.servlet.ServletException;
import javax.servlet.http.*;

import com.school.util.Database;

@WebServlet("/dbtest")
public class DbTestServlet extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp)
	throws ServletException, IOException
	{
		resp.setContentType("text/plain");
		String sql = "SELECT COUNT(*) FROM subjects";
		try (Connection c = Database.getConnection();
			Statement stm = c.createStatement();
			ResultSet rs = stm.executeQuery(sql)) {
				rs.next();
				resp.getWriter().println("The number of subjects is: " + rs.getInt(1));
			} catch(SQLException e) {
				resp.getWriter().println("error: " + e.getMessage());
			}
				
	}
}
