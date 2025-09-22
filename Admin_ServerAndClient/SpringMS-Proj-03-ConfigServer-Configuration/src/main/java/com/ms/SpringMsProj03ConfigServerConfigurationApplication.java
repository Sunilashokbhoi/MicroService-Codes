package com.ms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.config.server.EnableConfigServer;
import org.springframework.cloud.context.config.annotation.RefreshScope;

@SpringBootApplication
@EnableConfigServer
public class SpringMsProj03ConfigServerConfigurationApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringMsProj03ConfigServerConfigurationApplication.class, args);
	}

}
