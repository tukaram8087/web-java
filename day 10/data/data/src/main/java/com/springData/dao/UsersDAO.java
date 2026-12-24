package com.springData.dao;

import java.util.List;

import com.springData.entity.Users;

public interface UsersDAO {
    void createUser(Users objUser);
    Users findByUserName(String userName);
    List<Users> findAll();
}