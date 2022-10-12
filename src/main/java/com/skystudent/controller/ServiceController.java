package com.skystudent.controller;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.apache.tomcat.util.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.skystudent.dto.SaveRequestOnce;
import com.skystudent.dto.ServicesAndFields;
import com.skystudent.dto.TaskFileObject;
import com.skystudent.dto.User;
import com.skystudent.entity.Payment;
import com.skystudent.entity.Service_required_field;
import com.skystudent.entity.Services;
import com.skystudent.entity.TaskRequested;
import com.skystudent.repository.PaymentRepo;
import com.skystudent.repository.RecieptRepo;
import com.skystudent.repository.Services_required_fieldRepo;
import com.skystudent.repository.Task_requested_repo;
import com.skystudent.service.ServiceServices;

@RestController
@RequestMapping("service")
public class ServiceController {
	
	private static final Logger logger=LoggerFactory.getLogger(ServiceController.class);

	@Autowired
	private RecieptRepo  task_requested_repo;
	
	
	@Autowired
	private ServiceServices services;

	@Autowired
	private Services_required_fieldRepo required_field;

	@RequestMapping("/save")
	@CachePut("service")
	public Services saveService(@RequestBody Services services) {
		logger.info("saving service  {}",services);
		return this.services.save(services);
	}

	@RequestMapping("/saveField")
	public Service_required_field saveField(@RequestBody Service_required_field field) {
		logger.info("field adding {}",field);
		return required_field.save(field);
	}

	@RequestMapping("/get")
	@Cacheable("service")
	public List getAll() {
		return this.services.getAll();
	}
	
	
	@RequestMapping("/getlist")
	public List getAllList() {
		this.services.getServiceFieldList(null);
		return this.services.getAll();
	}

	@RequestMapping("/get/{id}")
	public List getField(@PathVariable Long id) {
		logger.info("service selected {}",id);
		return this.services.getServiceField(id);
	}

	@RequestMapping("/delete/{id}")
	@CacheEvict(value="service", allEntries=true)
	public void deleteField(@PathVariable Long id) {
		logger.info("Service deleted {} ",id);
		this.services.deleteById(id);
	}
	
	@RequestMapping("/saveRequest")
	public TaskRequested saveRequest(@RequestBody TaskRequested request) {
		logger.info("request saving {} ",request);
		return this.services.saveRequest(request);
	}

	@RequestMapping("/saveRequestFiles/{taskrequestedid}")
	public void saveRequestFiles(@RequestBody TaskFileObject[] files,@PathVariable("taskrequestedid") Long taskId) throws IOException {
		logger.info("saving files of requests taskid {}",taskId);
		this.services.saveFiles(files,taskId);
	}

	@RequestMapping("/getFilePathByTaskId/{taskId}")
	@ResponseBody
	public List getFilePath(@PathVariable("taskId") Long taskId) {
		
		return this.task_requested_repo.findByTask_request_id(taskId);
	}
	
	@PostMapping("/saveRequestOnce")
	public TaskRequested saveRequestOnce(@RequestBody SaveRequestOnce requestOnce) {
		logger.info("saving request at once");
		TaskRequested request=this.services.saveRequest(requestOnce.getRequest());
		this.services.saveFiles(requestOnce.getFiles(),request.getId());
		return request;
	}
	
	/*
	 * @GetMapping("/servicesFields") public List servicesFields() { return
	 * this.services.getAllServicesAndfields(); }
	 */
	

	@Autowired
	private PaymentRepo paymentRepo;
	
	@PostMapping("/getPrice")
	@ResponseBody
	public Payment getPayment() {
		return this.paymentRepo.findById(1L).get();
	}

}
