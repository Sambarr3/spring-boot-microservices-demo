package com.example.file_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

@SpringBootApplication
public class FileServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(FileServiceApplication.class, args);
	}

	// Register RestTemplate as a Spring bean so we can @Autowire it anywhere
	@Bean
	public RestTemplate restTemplate() {
		return new RestTemplate();
	}

}
