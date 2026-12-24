package com.dev.springDEMO;

import org.springframework.beans.BeansException;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.dev.Beans.Users;


public class App {
    public static void main(String[] args) {
        try (ClassPathXmlApplicationContext applicationContext = new ClassPathXmlApplicationContext("spring-beans.xml")) {
            Users objUsers = (Users) applicationContext.getBean("objUser");
            System.out.println(objUsers);
        } catch (BeansException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
}