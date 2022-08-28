package com.skystudent.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.skystudent.dto.TaskFileObject;
import com.skystudent.dto.User;
import com.skystudent.entity.Service_required_field;
import com.skystudent.entity.Services;
import com.skystudent.entity.TaskRequested;
import com.skystudent.repository.Services_required_fieldRepo;
import com.skystudent.service.ServiceServices;

@RestController
@RequestMapping("service")
public class ServiceController {

	@Autowired
	private ServiceServices services;

	@Autowired
	private Services_required_fieldRepo required_field;

	@RequestMapping("/save")
	public Services saveService(@RequestBody Services services) {
		return this.services.save(services);
	}

	@RequestMapping("/saveField")
	public Service_required_field saveField(@RequestBody Service_required_field field) {
		return required_field.save(field);
	}

	@RequestMapping("/get")
	public List getAll() {
		return this.services.getAll();
	}

	@RequestMapping("/get/{id}")
	public List getField(@PathVariable Long id) {
		return this.services.getServiceField(id);
	}

	@RequestMapping("/saveRequest")
	public void saveRequest(@RequestBody TaskRequested request) {
		System.out.println(request);
	}

	/*
	 * @RequestMapping("/saveRequestFiles/{taskrequestid}") public void
	 * saveRequestFiles(@RequestBody TaskFileObject[] files, @PathVariable Long
	 * taskrequestid) { System.out.println(Arrays.toString(files)); }
	 */
	@RequestMapping("/saveRequestFiles/{taskrequestid}")
	public void saveRequestFiles(@RequestParam("files") MultipartFile[] files,@RequestParam("user") User test, @PathVariable Long taskrequestid) {
		System.out.println(files.length);
		System.out.println(test);
	}
}
