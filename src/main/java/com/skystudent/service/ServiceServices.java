package com.skystudent.service;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.apache.tomcat.util.codec.binary.Base64;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.skystudent.dto.RecieptDto;
import com.skystudent.dto.ServicesAndFields;
import com.skystudent.dto.TaskFileObject;
import com.skystudent.entity.Reciept;
import com.skystudent.entity.Service_required_field;
import com.skystudent.entity.Services;
import com.skystudent.entity.TaskRequested;
import com.skystudent.entity.Task_request_files;
import com.skystudent.repository.RecieptRepo;
import com.skystudent.repository.ServicesRepo;
import com.skystudent.repository.Services_required_fieldRepo;
import com.skystudent.repository.TaskRequestRepo;
import com.skystudent.repository.Task_requested_repo;

@Service
public class ServiceServices {

	@Autowired
	private ServicesRepo servicesRepo;

	@Autowired
	private Task_requested_repo requested_repo;

	@Autowired
	private TaskRequestRepo taskRequestRepo;

	private final Path root = Paths.get("uploads/files");

	@Autowired
	private Services_required_fieldRepo fieldRepo;
	
	@Autowired
	private RecieptRepo  recieptRepo;

	public Services save(Services services) {
		return servicesRepo.save(services);
	}

	public List getAll() {
		return this.servicesRepo.findAll();
	}

	public List getServiceField(Long id) {
		return this.fieldRepo.findByService_id(id);
	}
	
	public List getServiceFieldList(List<String> id) {
		return this.fieldRepo.findByService_idList(id);
	}

	public void saveFiles(TaskFileObject[] files, Long taskId) {

		ArrayList<Task_request_files> taskRequests = new ArrayList<>();

		for (TaskFileObject taskFileObject : files) {
		///	System.out.println(Arrays.toString(files));
			try {
				String filename = UUID.randomUUID() + "." + taskFileObject.getFileType();
				File myObj = new File(this.root.toUri());
				// if (myObj.createNewFile()) {
				System.out.println("File created: " + myObj.getName());
				byte[] data = Base64.decodeBase64(taskFileObject.getBase64Data());
				Files.write(this.root.resolve(filename), data);

				Task_request_files task = new Task_request_files();
				task.setFilepath("/files/" + filename);
				task.setFilename(taskFileObject.getFilename());
				task.setTask_request_id(taskId);
				taskRequests.add(task);

				/*
				 * } else { System.out.println("File already exists."); }
				 */
			} catch (IOException e) {
				System.out.println("An error occurred.");
				e.printStackTrace();
			}
		}

		this.requested_repo.saveAll(taskRequests);

	}

	public TaskRequested saveRequest(TaskRequested requested) {
		return this.taskRequestRepo.save(requested);
	}

	public void deleteById(Long id) {
		this.servicesRepo.deleteById(id);
		this.fieldRepo.deleteByServiceId(id);
	}

	public Reciept saveReciept(RecieptDto taskFileObject) {
		try {
			Reciept r=new Reciept();
			Reciept x=this.recieptRepo.findByRequestId(taskFileObject.getRequestId());
			
			if(x!=null) {
				File f=new File(this.root+x.getFilename());
				if(f!=null) {
					f.delete();
				}
				r.setId(x.getId());
			}
			String filename = UUID.randomUUID() + "." + taskFileObject.getFileType();
			byte[] data = Base64.decodeBase64(taskFileObject.getFile64());
			Files.write(this.root.resolve(filename), data);
			
			r.setFilename("/files/" + filename);
			r.setRequestId(taskFileObject.getRequestId());
			return this.recieptRepo.save(r);
		} catch (IOException e) {
			System.out.println("An error occurred.");
			e.printStackTrace();
		}
		return null;
	}
	
	
	public void deleteAll(List<String> files) {
		files.stream().forEach((x)->{
			File f=new File("uploads"+x);
			if(f!=null) {
				f.delete();
			}
		});
	}
	
	
	/*
	 * public List<ServicesAndFields> getAllServicesAndfields() {
	 * List<ServicesAndFields> servicefiled=new ArrayList<ServicesAndFields>();
	 * List<List<Map<String, Object>>>
	 * list=this.recieptRepo.getAllServiceAndField(); List<Service_required_field>
	 * field=new ArrayList<Service_required_field>(); Services services=new
	 * Services(); list.stream().forEach(list2->{ list2.forEach(map->{
	 * if(!map.get("id").equals(services.getId())) { services.setId((Long)
	 * map.get("id")); services.setPrice((Integer) map.get("price"));
	 * services.setService_name((String) map.get("service_name"));
	 * services.setService_description((String) map.get("service_description")); }
	 * }); }); return null; }
	 */
}


