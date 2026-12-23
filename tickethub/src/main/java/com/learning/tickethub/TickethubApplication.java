package com.learning.tickethub;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class TickethubApplication {

	public static void main(String[] args) {
		SpringApplication.run(TickethubApplication.class, args);
	}

}
