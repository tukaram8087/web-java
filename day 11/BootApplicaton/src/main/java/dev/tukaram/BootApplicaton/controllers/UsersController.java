package dev.tukaram.BootApplicaton.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

public class UsersController {
	@PostMapping("/authenticate")
    public boolean authenticateUser(
            @RequestParam("userName") String userName,
            @RequestParam("password") String password) {
		System.out.println("hi adi");
        return "dac".equals(userName) && "dac@123".equals(password);
    }
}
