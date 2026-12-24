package org.spring.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.method.support.ModelAndViewContainer;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class MessageController {

	@RequestMapping("/welcome")
	public ModelAndView getMessage()
	{
		return new ModelAndView("welcome", "welcomeMessage", "Welcome to the MVC Code Done By Jayesh And Anant");
	}
	
}
