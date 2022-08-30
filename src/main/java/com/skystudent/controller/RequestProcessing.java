package com.skystudent.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.skystudent.entity.TaskRequested;
import com.skystudent.entity.Task_request_files;
import com.skystudent.service.RequestProcessingService;

@RestController
@RequestMapping("request_process")
public class RequestProcessing {

	@Autowired
	private RequestProcessingService processingService;

	@RequestMapping("/save")
	public TaskRequested saveRequest(@RequestBody TaskRequested requested) {

		return processingService.save(requested);
	}
	
	@RequestMapping("/savefiles")
	public Task_request_files savedeFiles(@RequestBody Task_request_files request_files) {
		
		return null;
	}

}
