package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableDiscoveryClient
@EnableFeignClients
public class BootMsProj03ConsumerMicroservice1Application {

	public static void main(String[] args) {
		SpringApplication.run(BootMsProj03ConsumerMicroservice1Application.class, args);
	}

}
