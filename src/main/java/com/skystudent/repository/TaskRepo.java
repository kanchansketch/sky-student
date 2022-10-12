package com.skystudent.repository;

import javax.transaction.Transactional;
import javax.websocket.server.PathParam;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.skystudent.entity.TaskUser;
@Transactional
@Repository
public interface TaskRepo extends JpaRepository<TaskUser,Long>{

	@Transactional
	@Modifying
	@Query(value="delete from task_user  where user_id=:id and request_id in (select r.id from task_requested r where r.status=0 and r.id in (select u.request_id from task_user u where u.user_id=:id))",nativeQuery = true)
	void deleteByUserid(@PathParam("id") Long id);

	@Modifying
	@Transactional
	@Query(value="Delete from task_user where request_id=:idea",nativeQuery = true)
	void deleteRequest(@Param("idea") Long idea);

}
