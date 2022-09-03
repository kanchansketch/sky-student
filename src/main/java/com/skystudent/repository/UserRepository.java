package com.skystudent.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skystudent.entity.Users;

@Repository
public interface UserRepository extends JpaRepository<Users,Long> {

	List findByRole(String string);

	Users findByUsername(String name);

}
