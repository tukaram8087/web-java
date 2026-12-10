package dev.tukaram.dao;

public interface UserDAO {
	public boolean validateUser(String userName, String password);

	public boolean createNewUser(String userName, String password, String name, String email);

	public boolean updatePassword(String userName, String password);
}
