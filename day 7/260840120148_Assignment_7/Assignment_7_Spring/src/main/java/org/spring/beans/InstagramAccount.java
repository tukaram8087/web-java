package org.spring.beans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class InstagramAccount implements Account {

	@Autowired
	@Qualifier("objUser")
	Users objUser;
	
	public Users getObjUser() {
		return objUser;
	}

	public void setObjUser(Users objUser) {
		this.objUser = objUser;
	}


	@Override
	public Users getUserProfile() {
		return objUser;
	}

}
