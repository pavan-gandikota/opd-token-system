package com.opd.token;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class OpdTokenApplication {

	public static void main(String[] args) {
		SpringApplication.run(OpdTokenApplication.class, args);
		System.out.println("✅ OPD Token System Started at http://localhost:8080");
	}

}
