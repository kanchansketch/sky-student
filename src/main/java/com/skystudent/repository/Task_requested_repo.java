package com.skystudent.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.skystudent.entity.Task_request_files;
@Repository
public interface Task_requested_repo extends JpaRepository<Task_request_files,Long> {

	@Query(value="SELECT * FROM task_request_files where task_request_id=:taskId",nativeQuery = true)
	List<Task_request_files> findByTask_request_id(Long taskId);

	@Modifying
	@Transactional
	@Query(value="Delete from task_request_files where task_request_id=:idea",nativeQuery = true)
	void deleteRequest(@Param("idea") Long idea);


}
