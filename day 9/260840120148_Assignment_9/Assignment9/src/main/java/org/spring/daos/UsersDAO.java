package org.spring.daos;

import org.spring.beans.Users;

public interface UsersDAO {

	public boolean authenticateUser(String username,String password);
	public void registerUser(Users objUser);
	
}
