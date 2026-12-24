package dev.tukaram.BootApplicaton;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;


@SpringBootApplication(scanBasePackages = {
	    "dev.tukaram.BootApplicaton.controllers",
	    "dev.tukaram.BootApplicaton.dao",
	    "dev.tukaram.BootApplicaton.services"
	})
	@EntityScan(basePackages = {"dev.tukaram.BootApplicaton.entity"})
	@EnableJpaRepositories(basePackages = {"dev.tukaram.BootApplicaton.repository"})
public class BootApplicatonApplication {

	public static void main(String[] args) {
		SpringApplication.run(BootApplicatonApplication.class, args);
		
	}

}
