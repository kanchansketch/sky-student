package com.skystudent.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skystudent.entity.Services;
@Repository
public interface ServicesRepo extends JpaRepository<Services,Long>{

}
