package com.nit.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="billing-service")
public interface IBillingServiceRestController {
	
	@GetMapping("/billing/api/info")
	public String fetchBillDetails();
}
