package com.nit.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/billing/api")//9901
public class BillingServiceController{
	@Value("${server.port}")
	private int port ;
	@Value("${eureka.instance.instance-id}")
	private String instanceId;
	
	@GetMapping("/info")
	public String getBillingInfo() {
		return "We accept card payment , UPI Payment ,Net banking ,COD--> port:: "+port+" InstanceId:: "+instanceId;
	}	
}
