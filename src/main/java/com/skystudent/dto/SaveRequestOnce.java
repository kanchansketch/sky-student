package com.skystudent.dto;

import java.util.Arrays;

import com.skystudent.entity.TaskRequested;

public class SaveRequestOnce {
	private TaskRequested request;
	private TaskFileObject[] files;
	public TaskRequested getRequest() {
		return request;
	}
	public void setRequest(TaskRequested request) {
		this.request = request;
	}
	public TaskFileObject[] getFiles() {
		return files;
	}
	public void setFiles(TaskFileObject[] files) {
		this.files = files;
	}
	@Override
	public String toString() {
		return "SaveRequestOnce [request=" + request + ", files=" + Arrays.toString(files) + "]";
	}
	
	

}
