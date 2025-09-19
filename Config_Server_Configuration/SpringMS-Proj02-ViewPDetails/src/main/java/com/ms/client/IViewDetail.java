package com.ms.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient("PersonalDetails")
public interface IViewDetail {
	@GetMapping("/personal/details")
	public String showDetails();
}
