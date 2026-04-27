package com.example.nails_studio;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
public class NailsStudioApplication {

	public static void main(String[] args) {
		SpringApplication.run(NailsStudioApplication.class, args);
	}

}
