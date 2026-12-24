package org.bits.boot.rest.bookapp.security;

import java.util.Collection;
import java.util.List;
import org.bits.boot.rest.bookapp.entity.Users;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

public class AuthenticateUserDetails implements UserDetails {

    private static final long serialVersionUID = 1L;
    private final Users user;

    public AuthenticateUserDetails(Users user) {
        this.user = user;
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority("ROLE_USER"));
    }

    @Override
    public String getPassword() {
        return user.getPassword();
    }

    @Override
    public String getUsername() {
        return user.getUserName();
    }
}
