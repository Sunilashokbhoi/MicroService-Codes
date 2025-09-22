package com.ms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ms.client.IViewDetail;

@RestController
@RequestMapping("/show")//8091

public class ViewDetailController {
	@Autowired
	private IViewDetail details;
	
	@GetMapping("/info")
	public String getDetails() {
		return "My Details is :: "+details.showDetails();
	}
}
