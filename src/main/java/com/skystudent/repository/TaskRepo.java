package com.skystudent.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skystudent.entity.TaskUser;

@Repository
public interface TaskRepo extends JpaRepository<TaskUser,Long>{

}
