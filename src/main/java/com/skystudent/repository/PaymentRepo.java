package com.skystudent.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.skystudent.entity.Payment;
@Repository
public interface PaymentRepo extends JpaRepository<Payment,Long>{

}
