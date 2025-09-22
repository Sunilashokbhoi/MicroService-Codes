package com.ms.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
@RefreshScope
@RestController
@RequestMapping("/personal")
public class PersonalDetailController {
	//This username And Pass Detail come from properties file and
	//and properties file are come frome remote location(github)
	//to help Config Client Server 
	
	@Value("${datasource.usernamre}")
	String username;
	@Value("${datasource.password}")
	String password;
	
	@GetMapping("/details")
	public String details() {
		return "Name : Vijay Kumar,"
				+"Add : Maharshtra"
				+"Mo. 5765623211"
				+ "Add : Maharashtra"
				+ "Form Config Server / "
				+ "username:: "+username+""
						+ "Password:: "+password;
		
	}
	
}
