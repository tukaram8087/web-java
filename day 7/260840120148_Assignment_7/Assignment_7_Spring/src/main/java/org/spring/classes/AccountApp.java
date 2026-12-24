package org.spring.classes;

import org.spring.beans.Account;
import org.spring.beans.InstagramAccount;
import org.spring.configurator.AppConfigurator;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class AccountApp {
	
	public static void main(String[] args) {
		
		AnnotationConfigApplicationContext applicationContext = new AnnotationConfigApplicationContext(AppConfigurator.class);
		Account account = (Account) applicationContext.getBean("instagramAccount");
		System.out.println(account);
		System.out.println(account.getUserProfile());
		applicationContext.close();
	}
	
}
