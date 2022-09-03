package com.skystudent.dto;

import java.util.Arrays;

import com.skystudent.entity.Service_required_field;
import com.skystudent.entity.Services;

public class ServiceWithField {
	private Services service;
	private Service_required_field[] fields;
	public Services getService() {
		return service;
	}
	public void setService(Services service) {
		this.service = service;
	}
	public Service_required_field[] getFields() {
		return fields;
	}
	public void setFields(Service_required_field[] fields) {
		this.fields = fields;
	}
	@Override
	public String toString() {
		return "ServiceWithField [service=" + service + ", fields=" + Arrays.toString(fields) + "]";
	}
	
	

}
