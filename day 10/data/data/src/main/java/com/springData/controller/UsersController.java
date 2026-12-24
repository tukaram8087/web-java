package com.springData.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;

import com.springData.dto.UsersDTO;
import com.springData.services.UsersService;

@Controller

public class UsersController {

    @Autowired
    private UsersService usersService;

    @GetMapping("/login")
    public String prepareUser(Model model) {
        model.addAttribute("objUser", new UsersDTO());
        return "login";
    }

    @PostMapping("/authenticate")
    public ModelAndView authenticate(@ModelAttribute("objUser") UsersDTO dto) {
        if (usersService.authenticateUser(dto.getUserName(), dto.getPassword())) {
            UsersDTO fullUser = usersService.getUserByName(dto.getUserName());
            return new ModelAndView("welcome", "data", fullUser);
        }
        else
            return new ModelAndView("failure", "message", "Invalid login");
    }
}