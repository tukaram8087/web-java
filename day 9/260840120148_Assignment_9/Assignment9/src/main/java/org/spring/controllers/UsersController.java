package org.spring.controllers;

import org.spring.beans.Users;
import org.spring.daos.UsersDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;

@Controller
public class UsersController {

	@Autowired
	HttpSession session;
	
	@Autowired
	UsersDAO userdao;
	
	@RequestMapping("/login")
	public void login(Model data)
	{
		data.addAttribute("objUser",new Users());
	}
	
	@RequestMapping("/authenticate")
	public String authenticate(@ModelAttribute("objUser") Users objUser)
	{
		if(userdao.authenticateUser(objUser.getUserName(), objUser.getPassword()))
		{
			session.setAttribute("username", objUser.getUserName());
			return "forward:category";
		}
		else
			return "forward:login";
	}
	
	@RequestMapping("/register")
	public void newUser(Model data)
	{
		data.addAttribute("objUser", new Users());
	}
	
	@RequestMapping("/validateuser")
	public String validateUser(@Valid @ModelAttribute("objUser") Users objUser,BindingResult result)
	{
		if(result.hasErrors())
			return "register";
		else
			return "forward:saveuser";
	}
	
	@RequestMapping("/saveuser")
	public String registerUser(@ModelAttribute("objUser") Users objUser)
	{
		userdao.registerUser(objUser);
		return "forward:login";
	}
	
//	@RequestMapping("/register")
//	public String saveUser(@ModelAttribute("objUser") Users objUser)
//	{
//		userdao.registerUser(objUser);
//		return "login";
//	}
}
