package com.skystudent.repository;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.skystudent.entity.Service_required_field;
@Repository
public interface Services_required_fieldRepo extends JpaRepository<Service_required_field,Long>{

	@Query(value = "SELECT * FROM service_required_field where service_id=:id",nativeQuery = true)
	List<Service_required_field> findByService_id(Long id);

	@Query(value = "SELECT * FROM service_required_field where service_id in (:id)",nativeQuery = true)
	List<Service_required_field> findByService_idList(List<String> id);
	
	@Modifying
	@Transactional
	@Query(value = "delete  FROM service_required_field where service_id=:id",nativeQuery = true)
	void deleteByServiceId(Long id);

}
