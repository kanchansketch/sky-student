package com.skystudent.dto;

public class TaskWithService {
	private Long id;
	private String name;
	private String phone;
	private boolean status;
	private String service_name;
	
	
	
	public TaskWithService(Long id, String name, String phone, boolean status, String service_name) {
		super();
		this.id = id;
		this.name = name;
		this.phone = phone;
		this.status = status;
		this.service_name = service_name;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPhone() {
		return phone;
	}
	public void setPhone(String phone) {
		this.phone = phone;
	}
	public boolean isStatus() {
		return status;
	}
	public void setStatus(boolean status) {
		this.status = status;
	}
	public String getService_name() {
		return service_name;
	}
	public void setService_name(String service_name) {
		this.service_name = service_name;
	}
	@Override
	public String toString() {
		return "TaskWithService [id=" + id + ", name=" + name + ", phone=" + phone + ", status=" + status
				+ ", service_name=" + service_name + "]";
	}
	
	

}
