package com.skystudent.dto;

import java.util.List;

import com.skystudent.entity.Service_required_field;
import com.skystudent.entity.Services;

public class ServicesList {
	private List<Services> services;
	private List<List<Service_required_field>> files;
	public List<Services> getServices() {
		return services;
	}
	public void setServices(List<Services> services) {
		this.services = services;
	}
	public List<List<Service_required_field>> getFiles() {
		return files;
	}
	public void setFiles(List<List<Service_required_field>> files) {
		this.files = files;
	}
	@Override
	public String toString() {
		return "ServicesList [services=" + services + ", files=" + files + "]";
	}
	
	
}
