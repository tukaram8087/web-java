package org.spring.configurator;

import org.spring.beans.Account;
import org.spring.beans.InstagramAccount;
import org.spring.beans.Users;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfigurator {

	@Bean
	public Users objUser()
	{
		return new Users();
	}
	
	@Bean
	public Account instagramAccount()
	{
		return new InstagramAccount();
	}
}
