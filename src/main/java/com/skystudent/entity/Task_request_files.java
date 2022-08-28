package com.skystudent.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
/**
 * {@link Task_request_files} Information used for saved file information that requested by User
 * @author kanch
 *
 */
@Entity
public class Task_request_files {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String filename;
	private String filepath;
	private Long task_request_id;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getFilename() {
		return filename;
	}
	public void setFilename(String filename) {
		this.filename = filename;
	}
	public String getFilepath() {
		return filepath;
	}
	public void setFilepath(String filepath) {
		this.filepath = filepath;
	}
	public Long getTask_request_id() {
		return task_request_id;
	}
	public void setTask_request_id(Long task_request_id) {
		this.task_request_id = task_request_id;
	}
	@Override
	public String toString() {
		return "Task_request_files [id=" + id + ", filename=" + filename + ", filepath=" + filepath
				+ ", task_request_id=" + task_request_id + "]";
	}
	
	
}
