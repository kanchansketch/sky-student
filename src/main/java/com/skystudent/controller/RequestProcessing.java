package com.skystudent.controller;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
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

	@Autowired
	private RequestProcessingService processingService;
	
	@Autowired
	private ServiceServices service;

	@RequestMapping("/save")
	public TaskRequested saveRequest(@RequestBody TaskRequested requested) {

		return processingService.save(requested);
	}
	
	@RequestMapping("/savefiles")
	public Task_request_files savedeFiles(@RequestBody Task_request_files request_files) {
		
		return null;
	}
	
	@GetMapping(value="/generateOrderId")
	public String generateOrder() {
		try {
		RazorpayClient razorpay = new RazorpayClient(Constant.api, Constant.secret);

		  JSONObject orderRequest = new JSONObject();
		  orderRequest.put("amount", Constant.amount); // amount in the smallest currency unit
		  orderRequest.put("currency", "INR");
		  orderRequest.put("receipt", "Order to ");

		  Order order = razorpay.orders.create(orderRequest);
		  return order.toString();
		} catch (RazorpayException e) {
		  // Handle Exception
		  System.out.println(e.getMessage());
		}
		return null;

		
	}
	
	@RequestMapping("/saveReciept")
	public Reciept savereciept(@RequestBody RecieptDto reciept) {
		return this.service.saveReciept(reciept);
	}

}
