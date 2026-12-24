package org.bits.web.assignment7.spring.config;

import org.bits.web.assignment7.spring.beans.Users;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = {"org.bits.web.assignment7.spring.beans"})
public class AppConfigurator {

    @Bean
    public Users customUser() {
        return new Users("batch2", "root", "Batch Two", "batch2@example.com");
    }
}
