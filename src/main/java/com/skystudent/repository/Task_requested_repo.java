package com.skystudent.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skystudent.entity.Task_request_files;
@Repository
public interface Task_requested_repo extends JpaRepository<Task_request_files,Long> {

}
