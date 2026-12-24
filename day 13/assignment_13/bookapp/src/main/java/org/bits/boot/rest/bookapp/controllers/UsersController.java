package org.bits.boot.rest.bookapp.controllers;

import org.bits.boot.rest.bookapp.entity.Users;
import org.bits.boot.rest.bookapp.repository.UsersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UsersController {

    @Autowired
    private UsersRepository usersRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/register")
    public String newUser(@RequestParam("userName") String userName,
                          @RequestParam("password") String password) {
        Users entity = new Users();
        String encPassword = passwordEncoder.encode(password);
        entity.setUserName(userName);
        entity.setName("defaultName");
        entity.setEmail("defaultEmail");
        entity.setPassword(encPassword);

        usersRepository.save(entity);
        return "success";
    }
}
