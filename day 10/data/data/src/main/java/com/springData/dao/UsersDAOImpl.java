package com.springData.dao;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.springData.entity.Users;
import com.springData.repository.UsersRepository;

@Component
public class UsersDAOImpl implements UsersDAO {

    @Autowired
    private UsersRepository usersRepo;

    @Override
    public void createUser(Users objUser) {
        usersRepo.save(objUser);
    }

    @Override
    public Users findByUserName(String userName) {
        return usersRepo.findById(userName).orElse(null);
    }

    @Override
    public List<Users> findAll() {
        List<Users> list = new ArrayList<>();
        usersRepo.findAll().forEach(list::add);
        return list;
    }
}
