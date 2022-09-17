package com.skystudent.repository;

import java.util.List;
import java.util.Map;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.skystudent.dto.TaskWithService;
import com.skystudent.entity.TaskRequested;

@Repository
public interface TaskRequestRepo extends JpaRepository<TaskRequested,Long>{

	@Query(value = "select * from task_requested where status=0 and id not in (select t.id from task_requested t,task_user tu where t.id=tu.request_id);",nativeQuery = true)
	List<TaskRequested> findByStatus();

	@Query(value = "select  t.id,t.name,t.phone,t.email,t.status,s.service_name from task_requested t left join services s on s.id=t.service_id,task_user tu where t.id=tu.request_id and tu.user_id=:id",nativeQuery = true)
	List<Map<String,String>> getAllTaskForThisUser(Long id);

	@Query(value = "SELECT t.id,t.name,t.phone,t.email,t.status,t.time,s.service_name FROM task_requested t left join services s on s.id=t.service_id",nativeQuery = true)
	List<Map<String,String>> findAllWithServices();

	@Query(value = "SELECT t.id,t.name,t.phone,t.email,t.status,t.time,s.service_name FROM task_requested t left join services s on s.id=t.service_id where time between :start and :end",nativeQuery = true)
	List<Map<String,String>> findAllWithServicesDateRange(String start, String end);



	
}
