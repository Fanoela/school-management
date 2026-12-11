package com.school.controller;

import java.io.IOException;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.annotation.*;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.ServletException;
import javax.servlet.http.*;

import com.school.model.User;

@WebFilter("/*")
public class AuthFilter implements Filter {
	
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException{
	HttpServletRequest req = (HttpServletRequest) request;
	HttpServletResponse resp = (HttpServletResponse) response;
	
	String path = req.getRequestURI().substring(req.getContextPath().length());
	
	if (path.equals("/login") || path.equals("/logout")) {
		chain.doFilter(request, response);
		return;
	}
	
	HttpSession session = req.getSession(false);
	User user = null;
	if (session != null) {
		user = (User) session.getAttribute("user");
	}
	if (user == null) {
		resp.sendRedirect(req.getContextPath() + "/login");
		return;
	}
	
	if (path.startsWith("/manager") && !user.getRole().equals("MANAGER")) {
		resp.sendError(HttpServletResponse.SC_FORBIDDEN);
		return;
	}
	
	
	chain.doFilter(request, response);
	}
}
