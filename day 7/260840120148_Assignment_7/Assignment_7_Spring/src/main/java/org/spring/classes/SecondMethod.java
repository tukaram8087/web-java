package org.spring.classes;

import org.spring.beans.Users;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class SecondMethod {
	
	public static void main(String[] args) {
		ClassPathXmlApplicationContext applicationContext = new ClassPathXmlApplicationContext("spring-beans.xml");
		Users objUser = (Users) applicationContext.getBean("objUser");
		System.out.println(objUser);
		applicationContext.close();
	}
	
}
