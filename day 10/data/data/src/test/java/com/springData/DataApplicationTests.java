package com.springData;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.springData.dto.UsersDTO;
import com.springData.services.UsersService;

@SpringBootTest
class DataApplicationTests {

	@Autowired
	private UsersService usersService;

	@Test
	void contextLoads() {
	}

	@Test
	void authenticatesValidAndRejectsInvalidPassword() {
		UsersDTO dto = new UsersDTO();
		dto.setUserName("login_test_user");
		dto.setPassword("login_test_password");
		dto.setName("Login Test");
		dto.setEmail("login-test@example.com");
		usersService.createUser(dto);

		assertTrue(usersService.authenticateUser("login_test_user", "login_test_password"));
		assertFalse(usersService.authenticateUser("login_test_user", "wrong_password"));
	}

}
