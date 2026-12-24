package com.springData.services;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.springData.dao.UsersDAO;
import com.springData.dto.UsersDTO;
import com.springData.entity.Users;

@Service
public class UsersServiceImpl implements UsersService {

    @Autowired
    private UsersDAO usersDAO;

    @Override
    public boolean authenticateUser(String userName, String password) {
        Users dbObjUsers = usersDAO.findByUserName(userName);
        if (dbObjUsers != null && dbObjUsers.getPassword() != null) {
            return dbObjUsers.getPassword().equals(password);
        }
        return false;
    }

    @Override
    public void createUser(UsersDTO dto) {
        Users objUser = new Users();
        BeanUtils.copyProperties(dto, objUser);
        usersDAO.createUser(objUser);
    }

    @Override
    public UsersDTO getUserByName(String userName) {
        Users objUser = usersDAO.findByUserName(userName);
        UsersDTO dto = new UsersDTO();
        if (objUser != null) {
            BeanUtils.copyProperties(objUser, dto);
        }
        return dto;
    }
}