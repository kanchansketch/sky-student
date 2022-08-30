package com.skystudent.dto;

public class TaskFileObject {
	private String filename;
	private String base64Data;
	private String fileType;
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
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
		return "TaskFileObject [filename=" + filename + ", base64Data="
				+ base64Data + ", fileType=" + fileType + "]";
	}
	
	
}
