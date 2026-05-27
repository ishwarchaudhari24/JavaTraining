package com.msedcl.main.service;

import org.springframework.stereotype.Service;

@Service
public class OrderService 
{
	
	private BillingService billingService;
	
	
	public OrderService(BillingService billingService) {
		super();
		this.billingService = billingService;
		System.out.println("OrderService : Parameterised Constructor :: Method Called");
	}


	public double placeOrder()
	{
		System.out.println("OrderService : placeOrder() :: Method Called");
		//billingService.getBillAmount();
		return billingService.getBillAmount();
	}
	

}
