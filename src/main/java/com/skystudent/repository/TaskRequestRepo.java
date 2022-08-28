package com.skystudent.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skystudent.entity.TaskRequested;

@Repository
public interface TaskRequestRepo extends JpaRepository<TaskRequested,Long>{

}
