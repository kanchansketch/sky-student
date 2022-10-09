package com.skystudent.controller;

import java.security.Principal;
import java.util.List;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.server.ServletServerHttpRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.skystudent.dto.DateRange;
import com.skystudent.entity.TaskRequested;
import com.skystudent.entity.Users;
import com.skystudent.repository.TaskRequestRepo;
import com.skystudent.repository.Task_requested_repo;
import com.skystudent.repository.UserRepository;

@Controller
@RequestMapping("/user")
public class UserController {
	private static final Logger logger=LoggerFactory.getLogger(UserController.class);
	
	@Autowired
	private TaskRequestRepo repo;
	
	@Autowired
	private Task_requested_repo  task_requested_repo;
	
	@Autowired
	private UserRepository userRepository;
	
	@RequestMapping
	public String userPage(Principal principal,ModelMap  m,HttpServletRequest req) {
		logger.info("User {} login at ip {}",principal.getName(),req.getRemoteAddr());
		Users u=this.userRepository.findByUsername(principal.getName());
		m.addAttribute("username", u.getName());
		//System.out.println(u.getName());
		return "user";
	}
	
	
	@RequestMapping("/saveStatus/{taskId}/{status}")
	@ResponseBody
	public boolean updateStatus(@PathVariable("taskId") Long taskId,@PathVariable("status") Long status) {
		logger.info("Task {} status to {} updating",taskId,status);
		Optional<TaskRequested> s=repo.findById(taskId);
		if(s.isPresent()) {
			TaskRequested task=s.get();
			task.setStatus(status!=0?true:false);
			this.repo.save(task);
			return true;
		}
		return false;
	}
	
	@RequestMapping("/getFilePathByTaskId/{taskId}")
	@ResponseBody
	public List getFilePath(@PathVariable("taskId") Long taskId) {
		
		return this.task_requested_repo.findByTask_request_id(taskId);
	}
	
	@RequestMapping("/getTaskListByUserId")
	@ResponseBody
	public List getTaskListByUserId(@RequestBody DateRange dateRange,Principal principal) {
		//System.out.println(principal.getName());
		Users u=this.userRepository.findByUsername(principal.getName());
		return this.repo.getAllTaskForThisUser1(u.getId(),dateRange.getStart(),dateRange.getEnd());
	}
}
