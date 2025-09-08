package com.example.calendar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CallApplication {

	public static void main(String[] args) {
		
		SpringApplication.run(CallApplication.class, args);
	
		System.out.println("calendar project");
		//http://localhost:8080/add	
	}

}
