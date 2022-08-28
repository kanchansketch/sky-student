package com.skystudent.dto;

import com.skystudent.entity.Service_required_field;
import com.skystudent.entity.Services;

import lombok.Data;

@Data
public class ServiceList {

	private Services service;
	private Service_required_field feild;
	public Services getService() {
		return service;
	}
	public void setService(Services service) {
		this.service = service;
	}
	public Service_required_field getFeild() {
		return feild;
	}
	public void setFeild(Service_required_field feild) {
		this.feild = feild;
	}
	@Override
	public String toString() {
		return "ServiceList [service=" + service + ", feild=" + feild + "]";
	}
	
	
}
