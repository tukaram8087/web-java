package org.bits.web.assignment7.spring;

import org.bits.web.assignment7.spring.beans.Users;
import org.bits.web.assignment7.spring.config.AppConfigurator;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class App {
    public static void main(String[] args) {
        try (ClassPathXmlApplicationContext xmlCtx = new ClassPathXmlApplicationContext("spring-beans.xml")) {
            Users xmlUser = xmlCtx.getBean("xmlUser", Users.class);
            System.out.println("XML Bean: " + xmlUser);
        }

        try (AnnotationConfigApplicationContext annCtx = new AnnotationConfigApplicationContext(AppConfigurator.class)) {
            Users compUser = annCtx.getBean("objUser", Users.class);
            System.out.println("Component Bean: " + compUser);
            compUser.getUserAccount().createAccount();

            Users customUser = annCtx.getBean("customUser", Users.class);
            System.out.println("Java @Bean: " + customUser);
        }
    }
}
