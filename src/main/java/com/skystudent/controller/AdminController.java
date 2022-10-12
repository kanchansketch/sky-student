package com.skystudent.controller;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.skystudent.dto.DateRange;
import com.skystudent.dto.ResponseDTO;
import com.skystudent.dto.ServiceWithField;
import com.skystudent.dto.TaskWithService;
import com.skystudent.entity.Payment;
import com.skystudent.entity.Reciept;
import com.skystudent.entity.Service_required_field;
import com.skystudent.entity.Services;
import com.skystudent.entity.TaskRequested;
import com.skystudent.entity.TaskUser;
import com.skystudent.entity.Users;
import com.skystudent.repository.PaymentRepo;
import com.skystudent.repository.RecieptRepo;
import com.skystudent.repository.Services_required_fieldRepo;
import com.skystudent.repository.TaskRepo;
import com.skystudent.repository.TaskRequestRepo;
import com.skystudent.repository.Task_requested_repo;
import com.skystudent.repository.UserRepository;
import com.skystudent.securityConfig.Constant;
import com.skystudent.service.ServiceServices;

@Controller
@RequestMapping("/admin")
public class AdminController {

	private static final Logger logger = LoggerFactory.getLogger(AdminController.class);

	@Autowired
	private TaskRequestRepo repo;

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private Task_requested_repo task_requested_repo;

	@Autowired
	private TaskRepo repo2;

	@Autowired
	private TaskRepo taskRepo;

	@Autowired
	private RecieptRepo recieptRepo;

	@RequestMapping
	public String adminPage(ModelMap map) {
		 Integer pricess=this.paymentRepo.findById(1L).get().getPrice();
		map.addAttribute("price",pricess==null?0:pricess);
		return "admin";
	}

	@RequestMapping("/getAll")
	@ResponseBody
	public List getRequests() {
		List s = this.repo.findAllWithServices();
		return s;
	}

	@RequestMapping("/getAllByDateRange")
	@ResponseBody
	public List getRequestsByDateRange(@RequestBody DateRange dateRange) {

		logger.info("Task information requested ");

		List s = this.repo.findAllWithServicesDateRange(dateRange.getStart(), dateRange.getEnd());
		return s;
	}

	@RequestMapping("/getAllPending")
	@ResponseBody
	public List getRequestsPending() {
		logger.info("Get all pending requests");
		return this.repo.findByStatus();
	}

	@RequestMapping("/createUser")
	public String getCreateUserPage(Principal principal, HttpServletRequest request) {
		logger.info("Create user page caller by {}  from ip {}", principal.getName(), request.getRemoteAddr());
		return "createUser";
	}

	@RequestMapping("/assignTask")
	public String assignTask(Principal principal, HttpServletRequest request) {
		logger.info("Assign task page caller by {}  from ip {}", principal.getName(), request.getRemoteAddr());
		return "assignTask";
	}

	@RequestMapping("/getAllUsers")
	@ResponseBody
	public List getUsers() {
		return this.userRepository.findByRole("ROLE_USER");
	}

	@RequestMapping("/saveUser")
	@ResponseBody
	public ResponseDTO saveUser(@RequestBody Users users, Principal principal, HttpServletRequest request) {
		logger.info("User saving by {}  from ip {} user {}", principal.getName(), request.getRemoteAddr(), users);
		ResponseDTO resp = new ResponseDTO();
		try {
			Users gotIt = this.userRepository.findByUsername(users.getUsername());
			if (gotIt!=null) {
				resp.setStatus("failure");
				resp.setMessage("Username already exists");
				resp.setData(null);
				return resp;
			}
			Users user = this.userRepository.save(users);
			resp.setStatus("success");
			resp.setMessage("User successfully register!");
			resp.setData(user);
			return resp;
		} catch (Exception e) {
			resp.setStatus("failure");
			resp.setMessage(e.getMessage());
			resp.setData(null);
			return resp;
		}
	}

	@RequestMapping("/assignTaskToUser")
	@ResponseBody
	public ResponseDTO assigntaskToUser(@RequestBody TaskUser taskUser, Principal principal, HttpServletRequest request) {
		logger.info("Assign task  by {}  from ip {} taskuser {}", principal.getName(), request.getRemoteAddr(),
				taskUser);
		TaskUser user=this.repo2.save(taskUser);
		ResponseDTO resp=new ResponseDTO();
		resp.setStatus("success");
		resp.setMessage("Task Successfully assigned");
		resp.setData(user);
		return resp;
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
	public boolean updateStatus(@PathVariable("taskId") Long taskId, @PathVariable("status") Long status) {
		Optional<TaskRequested> s = repo.findById(taskId);
		if (s.isPresent()) {
			TaskRequested task = s.get();
			task.setStatus(status != 0 ? true : false);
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

	@PostMapping("/saveServiceWithfield")
	@CacheEvict(value = "service", allEntries = true)
	@ResponseBody
	public ServiceWithField saveService(@RequestBody ServiceWithField services) {

		logger.info("saving services with field {}", services);

		Services service = this.services.save(services.getService());
		ArrayList<Service_required_field> list = new ArrayList<>();
		for (Service_required_field element : services.getFields()) {
			element.setService_id(service.getId());
			list.add(element);
		}
		this.required_field.saveAll(list);
		logger.info("saved services with field {} {}", services, list);
		return services;
	}

	@PostMapping("/desableUser/{id}")
	@ResponseBody
	public ResponseDTO desableUser(@PathVariable("id") Long id) {
		ResponseDTO resp=new  ResponseDTO();
		logger.info("User is desabling id {}", id);
		Optional<Users> user = this.userRepository.findById(id);
		if (user.isPresent()) {
			Users u = user.get();
			this.userRepository.deleteById(u.getId());
			this.taskRepo.deleteByUserid(u.getId());
			resp.setStatus("success");
			resp.setMessage("Successfully deleted record!");
			resp.setData(u);
			return resp;
		}
		resp.setStatus("failure");
		resp.setMessage("Record not found available!");
		resp.setData(null);
		return resp;
	}

	@Autowired
	private ServiceServices serviceServices;

	@PostMapping("/deleteRequest/{id}")
	@ResponseBody
	public void deleteRequest(@PathVariable("id") Long id) {

		logger.info("Deleting request id {}", id);

		ArrayList<String> fileList = new ArrayList<String>();
		Reciept cc = this.recieptRepo.findByRequestId(id);
		if (cc != null) {
			fileList.add(cc.getFilename());
		}

		this.task_requested_repo.findByTask_request_id(id).stream().forEach((x) -> {
			fileList.add(x.getFilepath());
		});
		serviceServices.deleteAll(fileList);
		this.recieptRepo.deleteRequest(id);
		this.task_requested_repo.deleteRequest(id);
		this.repo2.deleteRequest(id);
		this.repo.deleteRequest(id);
	}
	
	
	@Autowired
	private PaymentRepo paymentRepo;
	
	@PostMapping("/setIntialPrice/{price}")
	@ResponseBody
	public Payment setPayment(@PathVariable("price") Integer price) {
		Constant.amount=price*100;
		logger.warn("Constant amount {}",Constant.amount);
		Payment pay=new Payment();
		pay.setId(1L);
		pay.setPrice(price);
		pay=this.paymentRepo.save(pay);
		logger.warn("Databse amount {}",pay.getPrice());
		return pay;
	}
}
