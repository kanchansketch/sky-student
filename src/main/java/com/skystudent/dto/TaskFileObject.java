package com.skystudent.dto;

import org.springframework.web.multipart.MultipartFile;

public class TaskFileObject {
	private String filename;
	//User id who request this task
	private Long task_request_id;
	private String base64Data;
	private String fileType;
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public Long getTask_request_id() {
		return task_request_id;
	}
	public void setTask_request_id(Long task_request_id) {
		this.task_request_id = task_request_id;
	}
	public String getBase64Data() {
		return base64Data;
	}
	public void setBase64Data(String base64Data) {
		this.base64Data = base64Data;
	}
	public String getFileType() {
		return fileType;
	}
	public void setFileType(String fileType) {
		this.fileType = fileType;
	}
	@Override
	public String toString() {
		return "TaskFileObject [filename=" + filename + ", task_request_id=" + task_request_id + ", base64Data="
				+ base64Data + ", fileType=" + fileType + "]";
	}
	
	
}
