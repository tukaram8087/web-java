package dev.tukaram.BootApplicaton.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class welcome {

    @GetMapping("/welcome")
    public String welcome() {
        return "welcome to the first REST API";
    }
}