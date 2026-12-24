package org.bits.web.assignment7.spring.beans;

import org.springframework.stereotype.Component;

@Component("fbAccount")
public class FacebookAccount implements Account {

    @Override
    public void createAccount() {
        System.out.println("Facebook Account Created");
    }
}
