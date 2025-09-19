package com.nit.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nit.client.IBillingServiceRestController;

@RestController
@RequestMapping("/shopping-api")//6600
public class ShoppingController {
	@Autowired
	private IBillingServiceRestController consumer;
	
	@GetMapping("/details")
	public String displayShoppingDetails() {
		System.out.println("ShoppingContriller:: client comp class name::"+consumer.getClass());
		return "Diwali shopping for Family "+consumer.fetchBillDetails();
	}
}
