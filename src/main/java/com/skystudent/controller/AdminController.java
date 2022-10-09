package com.skystudent.controller;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.skystudent.dto.DateRange;
import com.skystudent.dto.ServiceWithField;
import com.skystudent.dto.TaskWithService;
import com.skystudent.entity.Reciept;
import com.skystudent.entity.Service_required_field;
import com.skystudent.entity.Services;
import com.skystudent.entity.TaskRequested;
import com.skystudent.entity.TaskUser;
import com.skystudent.entity.Users;
import com.skystudent.repository.RecieptRepo;
import com.skystudent.repository.Services_required_fieldRepo;
import com.skystudent.repository.TaskRepo;
import com.skystudent.repository.TaskRequestRepo;
import com.skystudent.repository.Task_requested_repo;
import com.skystudent.repository.UserRepository;
import com.skystudent.service.ServiceServices;

@Controller
@RequestMapping("/admin")
public class AdminController {

	private static final Logger logger=LoggerFactory.getLogger(AdminController.class);
	
	@Autowired
	private TaskRequestRepo repo;

	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private Task_requested_repo  task_requested_repo;

	@Autowired
	private TaskRepo repo2;
	
	@Autowired
	private TaskRepo taskRepo;
	
	@Autowired
	private RecieptRepo recieptRepo;

	@RequestMapping
	public String adminPage() {
		return "admin";
	}

	@RequestMapping("/getAll")
	@ResponseBody
	public List getRequests() {
		List s=this.repo.findAllWithServices();
		return s;
	}
	@RequestMapping("/getAllByDateRange")
	@ResponseBody
	public List getRequestsByDateRange(@RequestBody DateRange dateRange) {
		
		logger.info("Task information requested ");
		
		List s=this.repo.findAllWithServicesDateRange(dateRange.getStart(),dateRange.getEnd());
		return s;
	}

	@RequestMapping("/getAllPending")
	@ResponseBody
	public List getRequestsPending() {
		logger.info("Get all pending requests");
		return this.repo.findByStatus();
	}

	@RequestMapping("/createUser")
	public String getCreateUserPage(Principal principal,HttpServletRequest request) {
		logger.info("Create user page caller by {}  from ip {}",principal.getName(),request.getRemoteAddr());
		return "createUser";
	}

	@RequestMapping("/assignTask")
	public String assignTask(Principal principal,HttpServletRequest request) {
		logger.info("Assign task page caller by {}  from ip {}",principal.getName(),request.getRemoteAddr());
		return "assignTask";
	}

	@RequestMapping("/getAllUsers")
	@ResponseBody
	public List getUsers() {
		return this.userRepository.findByRole("ROLE_USER");
	}

	@RequestMapping("/saveUser")
	@ResponseBody
	public Users saveUser(@RequestBody Users users,Principal principal,HttpServletRequest request) {
		logger.info("User saving by {}  from ip {} user {}",principal.getName(),request.getRemoteAddr(),users);
		return this.userRepository.save(users);
	}

	@RequestMapping("/assignTaskToUser")
	@ResponseBody
	public TaskUser assigntaskToUser(@RequestBody TaskUser taskUser,Principal principal,HttpServletRequest request) {
		logger.info("Assign task  by {}  from ip {} taskuser {}",principal.getName(),request.getRemoteAddr(),taskUser);
		return this.repo2.save(taskUser);
	}

	@RequestMapping("/getTaskListByUserId/{userId}")
	@ResponseBody
	public List getTaskListByUserId(@PathVariable("userId") Long id) {

		return this.repo.getAllTaskForThisUser(id);
	}
	
	@RequestMapping("/getFilePathByTaskId/{taskId}")
	@ResponseBody
	public List getFilePath(@PathVariable("taskId") Long taskId) {
		
		return this.task_requested_repo.findByTask_request_id(taskId);
	}
	
	@RequestMapping("/saveStatus/{taskId}/{status}")
	@ResponseBody
	public boolean updateStatus(@PathVariable("taskId") Long taskId,@PathVariable("status") Long status) {
		Optional<TaskRequested> s=repo.findById(taskId);
		if(s.isPresent()) {
			TaskRequested task=s.get();
			task.setStatus(status!=0?true:false);
			this.repo.save(task);
			return true;
		}
		return false;
	}
	
	@RequestMapping("/addService")
	public String adService() {
		return "AddService";
	}
	
	

	@Autowired
	private ServiceServices services;

	@Autowired
	private Services_required_fieldRepo required_field;

	@RequestMapping("/saveServiceWithfield")
	@ResponseBody
	public ServiceWithField saveService(@RequestBody ServiceWithField services) {
		
		logger.info("saving services with field {}",services);
		
		Services service=this.services.save(services.getService());
		ArrayList<Service_required_field> list=new ArrayList<>();
		for (Service_required_field element : services.getFields()) {
			element.setService_id(service.getId());
			list.add(element);
		}
		this.required_field.saveAll(list);
		
		return services;
	}
	
	@PostMapping("/desableUser/{id}")
	@ResponseBody
	public Users desableUser(@PathVariable("id") Long id) {
		
		logger.info("User is desabling id {}",id);
		
		Optional<Users> user=this.userRepository.findById(id);
		if(user.isPresent()) {
			Users u=user.get();
			u.setEnabled("false");
			this.userRepository.save(u);
			this.taskRepo.findByUserid(u.getId());
			return u;
		}
		return null;
	}
	
	@Autowired
	private ServiceServices serviceServices;
	
	@PostMapping("/deleteRequest/{id}")
	@ResponseBody
	public void deleteRequest(@PathVariable("id") Long id) {
		
		logger.info("Deleting request id {}",id);
		
		ArrayList<String> fileList=new ArrayList<String>();
		Reciept cc=this.recieptRepo.findByRequestId(id);
		if(cc!=null) {
			fileList.add(cc.getFilename());
		}
		
		this.task_requested_repo.findByTask_request_id(id).stream().forEach((x)->{
			fileList.add(x.getFilepath());
		});
		serviceServices.deleteAll(fileList);
		this.recieptRepo.deleteRequest(id);
		this.task_requested_repo.deleteRequest(id);
		this.repo2.deleteRequest(id);
		this.repo.deleteRequest(id);
	}
}
