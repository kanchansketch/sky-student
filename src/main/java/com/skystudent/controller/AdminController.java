package com.skystudent.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.skystudent.entity.TaskRequested;
import com.skystudent.repository.TaskRequestRepo;

@Controller
@RequestMapping("/admin")
public class AdminController {
	
	@Autowired
	private TaskRequestRepo repo;

	@RequestMapping
	public String adminPage() {
		return "admin";
	}
	

	@RequestMapping("/getAll")
	@ResponseBody
	public List getRequests() {
		return this.repo.findAll();
	}
}
