package com.example.springboot103;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class Springboot103Application {

	public static void main(String[] args) {
		SpringApplication.run(Springboot103Application.class, args);
	}

}
