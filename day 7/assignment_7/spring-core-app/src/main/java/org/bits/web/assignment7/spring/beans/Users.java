package org.bits.web.assignment7.spring.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("objUser")
public class Users {

    @Value("cdac")
    private String userName;

    @Value("cdac@123")
    private String password;

    private String name;
    private String email;

    @Autowired
    @Qualifier("fbAccount")
    private Account userAccount;

    public Users() {
    }

    public Users(String userName, String password, String name, String email) {
        this.userName = userName;
        this.password = password;
        this.name = name;
        this.email = email;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Account getUserAccount() {
        return userAccount;
    }

    public void setUserAccount(Account userAccount) {
        this.userAccount = userAccount;
    }

    @Override
    public String toString() {
        return "Users [userName=" + userName + ", password=" + password + ", name=" + name + ", email=" + email + "]";
    }
}
