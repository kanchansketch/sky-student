package com.skystudent.dto;

import java.util.List;

import com.skystudent.entity.Service_required_field;
import com.skystudent.entity.Services;

public class ServicesAndFields {
	private Services services;
	private List<Service_required_field> field;
	public Services getServices() {
		return services;
	}
	public void setServices(Services services) {
		this.services = services;
	}
	public List<Service_required_field> getField() {
		return field;
	}
	public void setField(List<Service_required_field> field) {
		this.field = field;
	}
	@Override
	public String toString() {
		return "ServicesAndFields [services=" + services + ", field=" + field + "]";
	}

	
}
