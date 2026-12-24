package org.bits.web.assignment_6.dao;

import java.util.List;
import org.bits.web.assignment_6.entity.Users;

public interface UserDAO {
    Users authenticate(String userName, String password);
    List<Users> getAllUsers();
}