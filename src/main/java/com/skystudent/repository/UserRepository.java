package com.skystudent.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skystudent.entity.Users;

@Repository
public interface UserRepository extends JpaRepository<Users,Long> {

}
