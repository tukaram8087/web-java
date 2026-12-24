package org.spring.daos;

import org.spring.beans.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.PropertySource;
import org.springframework.core.env.Environment;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.ModelAttribute;

import jakarta.annotation.PostConstruct;

@Component
@PropertySource("classpath:db.properties")
public class UsersDAOImpl implements UsersDAO{

	@Autowired
	JdbcTemplate jdbctemplate;
	
	@Autowired
	Environment env;
	
	String authenticateQuery;
	String registerUser;
	@PostConstruct
	public void initialize()
	{
		 authenticateQuery = env.getProperty("sql.authenticate");
		 registerUser = env.getProperty("sql.registerUser");
	}
	
	@Override
	public boolean authenticateUser(String username,String password) {

		Users objDBUser = jdbctemplate.queryForObject(authenticateQuery,(rs,rowNum)->{
			Users objUser = new Users();
			objUser.setUserName(username);
			objUser.setPassword(rs.getString(2));
			objUser.setName(rs.getString(3));
			objUser.setEmail(rs.getString(4));
			
			return objUser;
		},username);
		
		if(objDBUser.getPassword().equals(password))
			return true;
		else
			return false;
	}

	@Override
	public void registerUser(Users objUser) {

		jdbctemplate.update(registerUser, objUser.getUserName(),objUser.getPassword(),objUser.getName(),objUser.getEmail());
		
		
	}

}
