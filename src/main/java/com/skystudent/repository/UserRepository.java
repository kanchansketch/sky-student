package com.skystudent.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;


import com.skystudent.entity.Users;

@Repository
public interface UserRepository extends JpaRepository<Users,Long> {

	@Query(value="select * from users where enabled=1 and role=:string",nativeQuery = true)
	List<Users> findByRole(String string);

	Users findByUsername(String name);

}
