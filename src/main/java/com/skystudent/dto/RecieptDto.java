package com.skystudent.dto;

public class RecieptDto {
	private String file64;
	private Long requestId;
	private String fileType;
	public String getFile64() {
		return file64;
	}
	public void setFile64(String file64) {
		this.file64 = file64;
	}
	public Long getRequestId() {
		return requestId;
	}
	public void setRequestId(Long requestId) {
		this.requestId = requestId;
	}
	
	public String getFileType() {
		return fileType;
	}
	public void setFileType(String fileType) {
		this.fileType = fileType;
	}
	@Override
	public String toString() {
		return "RecieptDto [file64=" + file64 + ", requestId=" + requestId + ", fileType=" + fileType + "]";
	}
	
	

}
