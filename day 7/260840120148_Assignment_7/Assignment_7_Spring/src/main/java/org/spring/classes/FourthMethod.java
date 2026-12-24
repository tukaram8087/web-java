package org.spring.classes;

import org.spring.beans.Users;
import org.spring.configurator.AppConfigurator;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class FourthMethod {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext applicationContext = new AnnotationConfigApplicationContext(AppConfigurator.class);
		Users objUser = (Users) applicationContext.getBean("objUser");
		System.out.println(objUser);
		applicationContext.close();
	}
	
}
