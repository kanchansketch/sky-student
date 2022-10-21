package com.skystudent.repository;

import java.util.Date;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.skystudent.entity.Services;
@Repository
@Transactional
public interface ServicesRepo extends JpaRepository<Services,Long>{
	
	@Query(value = "SELECT * FROM services ORDER BY id DESC",nativeQuery = true)
	List<Services> findAll();

	
	@Transactional
	@Modifying
	@Query(value = "delete FROM services where start_date like :now or start_date<:now1",nativeQuery = true)
	void deleteByEndDate(String now,String now1);


}
