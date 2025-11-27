package com.moviebooking.user_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class UserServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(UserServiceApplication.class, args);
        System.out.println("========================================");
        System.out.println("User Service Started on Port 8081");
        System.out.println("========================================");
	}
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}
