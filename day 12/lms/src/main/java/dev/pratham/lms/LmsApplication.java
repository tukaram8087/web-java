package dev.pratham.lms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {
		"dev.pratham.lms.dao",
		"dev.pratham.lms.services",
		"dev.pratham.lms.services",
		"dev.pratham.lms.controllers",
		"dev.pratham.lms.aop"
})
@EntityScan(basePackages = {
        "dev.pratham.lms.entity"
})
@EnableJpaRepositories(basePackages = {
        "dev.pratham.lms.repository"
})
public class LmsApplication {

	public static void main(String[] args) {
		SpringApplication.run(LmsApplication.class, args);
	}

}
