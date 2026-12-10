package dev.tukaram.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import jakarta.servlet.ServletContext;

public class UserDAOImpl implements UserDAO {
	Connection connection;
	PreparedStatement psvalidate;
	PreparedStatement psCreate;
	PreparedStatement psUpdate;

	public UserDAOImpl(ServletContext application) {
		connection = (Connection) application.getAttribute("globalConnection");
		try {
			psvalidate = connection.prepareStatement("select * from users where userName=? and password=?");
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	@Override
	public boolean validateUser(String userName, String password) {
		try {
			psvalidate.setString(1, userName);
			psvalidate.setString(2, password);
			try (ResultSet result = psvalidate.executeQuery()) {
				if (result.next()) {
					return true;
				} else {
					return false;
				}
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}

	@Override
	public boolean createNewUser(String userName, String password, String name, String email) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public boolean updatePassword(String userName, String password) {
		// TODO Auto-generated method stub
		return false;
	}
}