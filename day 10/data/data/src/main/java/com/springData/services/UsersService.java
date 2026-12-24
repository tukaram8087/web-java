package com.springData.services;

import com.springData.dto.UsersDTO;

public interface UsersService {
    boolean authenticateUser(String userName, String password);
    void createUser(UsersDTO dto);
    UsersDTO getUserByName(String userName);
}