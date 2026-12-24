
package com.omkar.boot.bookapp;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {
	    "com.omkar.boot.bookapp.dao",
	    "com.omkar.boot.bookapp.service",
	    "com.omkar.boot.bookapp.controller",
	    "com.omkar.boot.bookapp.dto"
	})
@EntityScan(basePackages = { "com.omkar.boot.bookapp.entity" })
@EnableJpaRepositories(basePackages = { "com.omkar.boot.bookapp.repository" })
public class BookappApplication {

    public static void main(String[] args) {
        SpringApplication.run(BookappApplication.class, args);
    }
}