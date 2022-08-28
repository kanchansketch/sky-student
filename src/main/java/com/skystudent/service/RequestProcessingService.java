package com.skystudent.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.skystudent.entity.TaskRequested;
import com.skystudent.repository.TaskRequestRepo;

@Service
public class RequestProcessingService {

	@Autowired
	private TaskRequestRepo requestRepo;
	
	public TaskRequested save(TaskRequested requested) {
		return requestRepo.save(requested);
	}
}
