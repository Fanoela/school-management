package com.school.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import com.school.util.Database;

import java.sql.ResultSet;

import com.school.model.User;
import com.school.util.Database;


public class UserDao {
	public User findByUsername(String username) throws SQLException{
		String sql = "SELECT id, username, password_hash, full_name, role FROM users WHERE username = ?";
		
		try (Connection c = Database.getConnection();
				PreparedStatement ps = c.prepareStatement(sql)
				){
			ps.setString(1, username);
			ResultSet rs = ps.executeQuery();
			
			if (rs.next()) {
				return new User(
						rs.getInt("id"),
						rs.getString("username"),
						rs.getString("password_hash"),
						rs.getString("full_name"),
						rs.getString("role")
						);
			}
			return null;
		}
	}
}
