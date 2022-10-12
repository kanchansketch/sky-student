package com.skystudent.repository;

import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.skystudent.dto.ServicesAndFields;
import com.skystudent.entity.Reciept;

@Repository
public interface RecieptRepo extends JpaRepository<Reciept,Long>{

	@Query(value = "SELECT * FROM reciept where request_id=:taskId",nativeQuery = true)
	List<Reciept> findByTask_request_id(Long taskId);

	@Query(value = "SELECT * FROM reciept where request_id=:requestId",nativeQuery = true)
	Reciept findByRequestId(Long requestId);

	@Modifying
	@Transactional
	@Query(value="Delete from reciept where request_id=:idea",nativeQuery = true)
	void deleteRequest(@Param("idea") Long idea);
	
	@Query(value="select s.id,s.service_description,s.service_name,s.price,f.field_name,f.filed_type,f.service_id from services s,service_required_field f where s.id=f.service_id;",nativeQuery = true)
	List<List<Map<String,Object>>> getAllServiceAndField();

}
