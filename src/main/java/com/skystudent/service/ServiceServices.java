package com.skystudent.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.skystudent.entity.Service_required_field;
import com.skystudent.entity.Services;
import com.skystudent.repository.ServicesRepo;
import com.skystudent.repository.Services_required_fieldRepo;

@Service
public class ServiceServices {

	@Autowired
	private ServicesRepo servicesRepo;
	
	@Autowired
	private Services_required_fieldRepo fieldRepo;
	
	public Services save(Services services) {
		return servicesRepo.save(services);
	}
	public List getAll() {
		return this.servicesRepo.findAll();
	}
	public List getServiceField(Long id) {
		return this.fieldRepo.findByService_id(id);
	}
}
