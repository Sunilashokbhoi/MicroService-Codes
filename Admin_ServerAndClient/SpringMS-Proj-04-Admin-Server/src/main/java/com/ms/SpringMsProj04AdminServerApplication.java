package com.ms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import de.codecentric.boot.admin.server.config.EnableAdminServer;

@EnableAdminServer
@SpringBootApplication
public class SpringMsProj04AdminServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringMsProj04AdminServerApplication.class, args);
	}

}
