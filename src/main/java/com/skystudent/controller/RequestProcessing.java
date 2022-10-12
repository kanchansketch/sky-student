package com.skystudent.controller;

import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;
import com.skystudent.dto.RecieptDto;
import com.skystudent.entity.Reciept;
import com.skystudent.entity.TaskRequested;
import com.skystudent.entity.Task_request_files;
import com.skystudent.securityConfig.Constant;
import com.skystudent.service.RequestProcessingService;
import com.skystudent.service.ServiceServices;

@RestController
@RequestMapping("request_process")
public class RequestProcessing {

	private static final Logger logger=LoggerFactory.getLogger(RequestProcessing.class);
	
	
	@Autowired
	private RequestProcessingService processingService;
	
	@Autowired
	private ServiceServices service;

	@RequestMapping("/save")
	public TaskRequested saveRequest(@RequestBody TaskRequested requested) {
		logger.info("Task Request saving {}",requested);
		return processingService.save(requested);
	}
	
	@RequestMapping("/savefiles")
	public Task_request_files savedeFiles(@RequestBody Task_request_files request_files) {
		
		return null;
	}
	
	@GetMapping(value="/generateOrderId")
	public String generateOrder() {
		logger.info("Order generating");
		
		try {
		RazorpayClient razorpay = new RazorpayClient(Constant.api, Constant.secret);

		  JSONObject orderRequest = new JSONObject();
		  orderRequest.put("amount", Constant.amount); // amount in the smallest currency unit
		  orderRequest.put("currency", "INR");
		  orderRequest.put("receipt", "Order to ");

		  Order order = razorpay.orders.create(orderRequest);
		  System.out.println( order.toString());
		  return order.toString();
		} catch (RazorpayException e) {
		  // Handle Exception
		  System.out.println(e.getMessage());
		}
		return null;

		
	}
	
	@RequestMapping("/saveReciept")
	public Reciept savereciept(@RequestBody RecieptDto reciept) {
		logger.info("Updating status and saving reciept.");
		return this.service.saveReciept(reciept);
	}

}
