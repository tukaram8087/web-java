package dev.tukaram.security;

import java.util.Collection;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import dev.tukaram.securityEntity.Users;


	public class AuthenticateUserDetails implements UserDetails
	{
	final Users user;
	public AuthenticateUserDetails (Users user) {
	this.user = user;
	}
	@Override
	public Collection<? extends GrantedAuthority>
	getAuthorities() {
	// TODO Auto-generated method stub
	return List.of(new
	SimpleGrantedAuthority ("ROLE_USER"));
	}
	@Override
	public @Nullable String getPassword() {
	// TODO Auto-generated method stub
	return user.getPassword();
	}
	@Override
	public String getUsername() {
	// TODO Auto-generated method stub
	return user.getUserName();
	}
	}
